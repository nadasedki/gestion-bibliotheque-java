package service;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import dao_json.Empreintdao;
import entites.Client;
import entites.DateManipulateur;
//import dao_json.Livredao;
import entites.Empreint;
//import entites.livre;
import presentation.Empreintepresent;
import presentation.MainInput;
public class Emprientservice {
        
	
	static SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy");   
	

	
		 public static void ajouterEmprientlivre() {
		        
			 Empreintepresent.showEmpreints();
		        
			 Empreint Emprient = MainInput.Emprientlivre();
			 if(!Backlisteservice.clientExistsWithCin(Emprient.getCin())) {
			if( Livreservice.existeLivre(Emprient.getId())&&Abonnementservice.valideAbonnement(Emprient.getCin())) { 
			 Empreintdao.addEmpreint(Emprient);
			 Abonnementservice.modifieAbonnement(Emprient.getCin());
			 //livre Livre = Livredao.getlivreByCin(Emprient.getId());
			 Livreservice.nbrLivredown(Emprient.getId());
		    }else {
		    	if(!Livreservice.existeLivre(Emprient.getId())) {
		    	System.out.println("livre n'est pas disponible");
		    	}else {
		    	 System.out.println("le nombre d'empreinte de client est insuffisant ou l'abonnement est invalide ");
		    	}
		    }
			 }else {
				 System.out.println(" client dans la blackliste doit payer 5dt penalité");
			 }
		 }
		 
		 
		 public static void ajouterEmprientmagazine() {
		        
			 Empreintepresent.showEmpreints();
		        
			 Empreint Emprient = MainInput.Emprientmagazine();
			if( Magazineservice.existeMagazine(Emprient.getId())&&Abonnementservice.valideAbonnement(Emprient.getCin())) { 
			 Empreintdao.addEmpreint(Emprient);
			 Abonnementservice.modifieAbonnement(Emprient.getCin());
			 //livre Livre = Livredao.getlivreByCin(Emprient.getId());
			 Magazineservice.nbrMagazinedown(Emprient.getId());
		    }else {
		    	if(!Magazineservice.existeMagazine(Emprient.getId())) {
		    	System.out.println("Magazine n'est pas disponible");
		    	}else {
		    	 System.out.println("le nombre d'empreinte de client est insuffisant ou l'abonnement est invalide ");
		    	}
		    }
		 }
		 
		 public static void ajouterEmprientdvd() {
		        
			 Empreintepresent.showEmpreints();
		        
			 Empreint Emprient = MainInput.Emprientdvd();
			if( Dvdservice.existedvd(Emprient.getId())&&Abonnementservice.valideAbonnement(Emprient.getCin())) { 
			 Empreintdao.addEmpreint(Emprient);
			 Abonnementservice.modifieAbonnement(Emprient.getCin());
			 //livre Livre = Livredao.getlivreByCin(Emprient.getId());
			 Dvdservice.nbrdvddown(Emprient.getId());
		    }else {
		    	if(!Dvdservice.existedvd(Emprient.getId())) {
		    	System.out.println("dvd n'est pas disponible");
		    	}else {
		    	 System.out.println("le nombre d'empreinte de client est insuffisant ou l'abonnement est invalide ");
		    	}
		    }
		 }
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		public static void afficherEmprients() {
			
			Empreintepresent.showEmpreints();
			
	}
		
		
public static List<Client> afficherEmprientsrendu() {
		 
		 
	        List<Client> Clients = new ArrayList<Client>();
			
	        List< Empreint>    Empreints = Empreintdao.getAll();	
	
	 for (Empreint i: Empreints){
		 
		//String s= i.getDate_retour();
		 String strNew = (i.getDate_retour()).replace("\\", "");
		 
		 Date datef = new Date();
		 DateManipulateur dm = new DateManipulateur();
		   Date df=dm.addDays(datef,1);
		
		 String d = formatter1.format(df);  
		try {
			datef = formatter1.parse(strNew );
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
	        
	        //Date  d = new Date();
	        //Date date = new Date();  
	        //SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");  
	        //String strDate = formatter1.format(date); 
	        strNew = formatter1.format(df); 
			//if(df.compareTo(d)==0 ) {
	       // strDate =strDate.replace(" ","" );
	        
	        if(strNew.equals(d) ) {
	        	System.out.println("empret");
				String c = i.getCin();
			Client client= Clientservice.getclientByCin(c);
			Clients.add(client);
			
			}}
	return Clients;
	 }

		









		 public static boolean EmprientExistsWithCin(String  cin, String  id,String elem){
		        List<Empreint> Empreints = Empreintdao.getAll();
		        for (Empreint i: Empreints){
		            if ((i.getCin()==cin)&&i.getId().equals(id)&&i.getElement().equals(elem))
		                return true;
		        }
		        return false;
		    }

		 public static Empreint getEmprientByCin(String cin, String id,String elem){
		        List<Empreint> Empreints = Empreintdao.getAll();
		        for (Empreint i: Empreints){
		            if (i.getCin().equals(cin)&&i.getId().equals(id)&&i.getElement().equals(elem))
		            { return i;
		               }
		        }
		        return null;
		    }
		 
		 public static void afficherEmprient() {
			 String cin,id,elem;
		        List<Empreint> Empreints = Empreintdao.getAll();
		        if (!Empreints.isEmpty()) {
		           
		            
		            cin = MainInput.scancin();
		            id = MainInput.scannid();
		            elem = MainInput.scanelem();
		            Empreint Empreint = getEmprientByCin(cin,id,elem);
		            if (Empreint != null) {
		            	Empreintepresent.showEmpreint(Empreint);
		            } else {
		                System.out.println("CANNOT FIND Empreint !");
		            }
		        }else {
		            System.out.println("THERE ARE NO  Empreints  AT THE MOMENT !");
		        }
		}
		 public static void supprimerEmprient() {
			// List<Client> Clients = new ArrayList<Client>();//liste de client de black list
			 List<Empreint> allEmpreints = Empreintdao.getAll();
		        if (allEmpreints.isEmpty())
		            System.out.println("YOU DON'Y HAVE ANY Empreints AT THE MOMENT !");
		        else {
		        
			 String cin =MainInput.scancin();
			 String id =MainInput.scannid();
			 String elem =MainInput.scanelem();
			 Empreint c =Empreintdao.getEmpreintByCin1( cin,id);
			 if(cin.equals(null)) {
				 System.out.println("Empreint non trouvable!!!");
			 }else {
				 
				 Empreintepresent.showEmpreint(c);
				 Livreservice.nbrLivreup(c.getId());
				  String dr =c.getDate_retour().replace("\\", "");;
				  Date ddr=new Date();
				  Date d =new Date();
				  try {
					 ddr = new SimpleDateFormat("dd/MM/yyyy").parse(dr );
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				 if(d.after(ddr)) {
					//ajout a la black liste c.getCin()
					 System.out.println("  le client est dans la blacklist  doit payee 5 dt comme pénalité");
					 Backlisteservice.ajouterclient();
				 }		  
				 allEmpreints.removeIf(cl ->( cl.getCin().equals(cin)&&cl.getId().equals(id)&&cl.getElement().equals(elem))); // Lambda expression to avoid concurrent modification exception
				 Empreintdao.addListEmpreints(allEmpreints);
	             
			 }
			 
			 
			 
			 
		        } 
		 }
}


