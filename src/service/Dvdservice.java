package service;

import java.util.ArrayList;
import java.util.List;

import dao_json.Dvddao;

import entites.DvD;
import presentation.Dvdpresent;
import presentation.MainInput;

public class Dvdservice {
	 public static void nbrdvdup( String isbn) {
	       
	        List<DvD> Livres = Dvddao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	        	DvD Livre = Dvddao.getdvdByCin(isbn);
	            //supp
	            supprimerdvdc(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l+1);
	            	//ajout
	            	Dvddao.adddvd(Livre); 
	            } else {
	                System.out.println("CANNOT FIND dvd !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  dvds  AT THE MOMENT !");
	        }
	}
	 public static  void nbrdvddown( String isbn) {
	       
	        List< DvD> Livres =  Dvddao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            DvD Livre = Dvddao.getdvdByCin(isbn);
	            //supp
	            supprimerdvdc(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l-1);
	            	//ajout
	            	Dvddao.adddvd(Livre); 
	            } else {
	                System.out.println("CANNOT FIND dvd!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  dvds  AT THE MOMENT !");
	        }
	}
	 
	 public static boolean existedvd(String isbn) {
	        
	        List<DvD> Livres = Dvddao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            DvD Livre = Dvddao.getdvdByCin(isbn);
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	if(Livre.getNbrElem()==0) {
	            		return false;
	            	}else {
	            		return true;
	            	}
	            } else {
	                //System.out.println("CANNOT FIND  livre!");
	                return false;
	            }
	        }else {
	            //System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	            return false;
	        }
	        
			
	}/*
	 public static livre getLivre(String isbn) {
	        
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            livre Livre = Livredao.getlivreByCin(isbn);
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	return Livre;
	            } else {
	                System.out.println("CANNOT FIND  livre!");
	                return null;
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	            return null;
	        }
	}*/
	 public static void afficherdvd() {
	        String isbn;
	        List<DvD> Livres = Dvddao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            isbn = MainInput.scannid();
	            DvD Livre = Dvddao.getdvdByCin(isbn);
	            if (Livre.getIdDvd() != null) {
	            	 Dvdpresent.showdvd(Livre);
	            } else {
	                System.out.println("CANNOT FIND  dvd!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  dvds  AT THE MOMENT !");
	        }
	}
	 
	 public static void afficherdvdtitre() {
	        String titre;
	        List<DvD> Livres = Dvddao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            titre = MainInput.scanntitre();
	            List<DvD> ls = new ArrayList<DvD>();
	            ls = Dvddao.getdvdBytitre(titre);
	            if (ls != null) {
	            	 Dvdpresent.showdvds(ls);
	            } else {
	                System.out.println("CANNOT FIND  dvd!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  dvds  AT THE MOMENT !");
	        }
	}
	 public static void ajouterdvd() {
	        
	        //Livrepresente.showlivres();
	        
	        DvD livre = MainInput.dvd();
	        
	        Dvddao.adddvd(livre); //Adding the new engineer to the list of engineers
	    }

	public static void afficherdvds() {
		
		Dvdpresent.showdvds();
		
	}
public static void supprimerdvd() {
		 
		 List<DvD> alllivres = Dvddao.getAll();
	        if (alllivres.isEmpty())
	            System.out.println("YOU DON'Y HAVE ANY dvds AT THE MOMENT !");
	        else {
		 String cin =MainInput.scannid();
		 DvD l =Dvddao.getdvdByCin( cin);
		 if(l.equals(null)) {
			 System.out.println("dvd non trouvable!!!");
		 }else {
			 Dvdpresent.showdvd( l);
			 //Clientpresentation.showclient(c);
			 alllivres.removeIf(cl -> cl.getIdDvd().equals(cin)); // Lambda expression to avoid concurrent modification exception
			 Dvddao.addListdvds(alllivres);
          
		 }
		 
		 
		 
		 
	        } 
	 }
public static void supprimerdvdc(DvD cl) {
	 
	 List<DvD> alllivres = Dvddao.getAll();
  if (alllivres.isEmpty())
      System.out.println("YOU DON'Y HAVE ANY dvds AT THE MOMENT !");
  else {
 	 //livre l =Livredao.getlivreByCin( cin);
		 //Clientpresentation.showclient(c);
		 alllivres.remove(cl); // Lambda expression to avoid concurrent modification exception
		 Dvddao.addListdvds(alllivres);
  }
  
	 }
	 
	 
	 
	 

}
