package service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import dao_json.Abonnementdao;

//import dao_json.Livredao;
import entites.Abonnement;
import entites.DateManipulateur;
//import entites.Date;
//import entites.livre;
import presentation.Abonnementpresent;

import presentation.MainInput;

public class Abonnementservice {
    static SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy"); 
	public static boolean valideAbonnement(String cin) {
		
        List<Abonnement> Adonnements = Abonnementdao.getAll();
        if (!Adonnements.isEmpty()) {
           
            
            //cin = MainInput.scannid();
            Abonnement Abonnement = Abonnementdao.getAbonnementByCin(cin);
            if (Abonnement.getCin() != null) {
            	//Abonnementpresent.showAbonnement(Abonnement);
            	//Abonnement.getDate_fin()
            	Date datef=new Date();
            	DateManipulateur dm = new DateManipulateur();
            	datef = dm.addDays(datef, -1);
            	Date d=new Date();
            	//datef= Abonnement.getDate_fin();
            	try {
            		
            		 String strNew = (Abonnement.getDate_fin());
            		 strNew.replace("\\", "");
					 datef= formatter1.parse(strNew );
					 System.out.println(datef);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            	if((Abonnement.getNbr_emprunte()!=0)&&d.before(datef)) {
            		return true;
            	}else {
            		if((Abonnement.getNbr_emprunte()!=0)){
            		return true;
            		}else {
            			return false;
            		}
            	}
            } else {
                //System.out.println("CANNOT FIND  Abonnement!");
                return false;
            }
        }else {
            //System.out.println("THERE ARE NO  Abonnements  AT THE MOMENT !");
            return false;
        }
		
}

	public static void afficherAdonnement() {
		String cin;
        List<Abonnement> Adonnements = Abonnementdao.getAll();
        if (!Adonnements.isEmpty()) {
           
            
            cin = MainInput.scannid();
            Abonnement Abonnement = Abonnementdao.getAbonnementByCin(cin);
            if (Abonnement != null) {
            	Abonnementpresent.showAbonnement(Abonnement);
            } else {
                System.out.println("CANNOT FIND  Abonnement!");
            }
        }else {
            System.out.println("THERE ARE NO  Abonnements  AT THE MOMENT !");
        }
}
	public static void modifieAbonnement(String cin) {
		
        List<Abonnement> Adonnements = Abonnementdao.getAll();
        if (!Adonnements.isEmpty()) {
           
            
            cin = MainInput.scannid();
            Abonnement Abonnement = Abonnementdao.getAbonnementByCin(cin);
            if (Abonnement != null) {
            	//Abonnementpresent.showAbonnement(Abonnement);
            	//supp
            	supprimerAbonnement( Abonnement);
            	long n=Abonnement.getNbr_emprunte()-1;
            	Abonnement.setNbr_emprunte(n);
            	//sajou
            	ajouterAdonnement( Abonnement);
            } else {
                System.out.println("CANNOT FIND  Abonnement!");
            }
        }else {
            System.out.println("THERE ARE NO  Abonnements  AT THE MOMENT !");
        }
}
	/*public static void modifieAbonnement(String cin) {
        
		   Abonnementpresent.showAbonnements();
	        
		   Abonnement Abonnement = MainInput.Abonnement();
	        
	        Abonnementdao.addAbonnement(Abonnement); //Adding the new engineer to the list of engineers
	    }

	public static void afficherAdonnements() {
		
		Abonnementpresent.showAbonnements();
		
	}*/
 public static void ajouterAdonnement() {
        
	   Abonnementpresent.showAbonnements();
        
	   Abonnement Abonnement = MainInput.Abonnement();
        if(Clientservice.clientExistsWithCin(Abonnement.getCin())) {
        Abonnementdao.addAbonnement(Abonnement);
        }else {
        	Clientservice.ajouterclient();
        	Abonnementdao.addAbonnement(Abonnement);
        }
    }

public static void afficherAdonnements() {
	
	Abonnementpresent.showAbonnements();
	
}


public static void supprimerAbonnement() {
	 
	 List<Abonnement> allAbonnements = Abonnementdao.getAll();
       if (allAbonnements.isEmpty())
           System.out.println("YOU DON'Y HAVE ANY Abonnements AT THE MOMENT !");
       else {
	 String cin =MainInput.scannid();
	 Abonnement c =Abonnementdao.getAbonnementByCin( cin);
	 if(cin.equals(null)) {
		 System.out.println("Abonnement non trouvable!!!");
	 }else {
		 
		 Abonnementpresent.showAbonnement(c);
		 allAbonnements.removeIf(cl -> cl.getCin().equals(cin)); // Lambda expression to avoid concurrent modification exception
		 Abonnementdao.addListAbonnements(allAbonnements);
        
	 }
	 
	 
	 
	 
       } 
}


public static void supprimerAbonnement(Abonnement Abonnement) {
	 
	 List<Abonnement> allAbonnements = Abonnementdao.getAll();
      if (allAbonnements.isEmpty())
          System.out.println("YOU DON'Y HAVE ANY Abonnements AT THE MOMENT !");
      else {
	 //String cin =MainInput.scannid();
	 /*Abonnement c =Abonnementdao.getAbonnementByCin( cin);
	 if(cin.equals(null)) {
		 //System.out.println("Abonnement non trouvable!!!");
	 }else {
	*/	 
		 //Abonnementpresent.showAbonnement(c);
		 allAbonnements.remove(Abonnement); // Lambda expression to avoid concurrent modification exception
		 Abonnementdao.addListAbonnements(allAbonnements);
       
	 }
	 
	 
	 
	 
      } 




public static void ajouterAdonnement( Abonnement  Abonnement) {
    
	  // Abonnementpresent.showAbonnements();
     
	  // Abonnement Abonnement = MainInput.Abonnement();
    // if(Clientservice.clientExistsWithCin(Abonnement.getCin())) {
     Abonnementdao.addAbonnement(Abonnement);
    /* }else {
     	Clientservice.ajouterclient();
     }*/
     
 }









}





















