package service;

import java.util.ArrayList;
import java.util.List;


import dao_json.Magazinedao;
import entites.Magazine;
import presentation.Magazinepresent;
import presentation.MainInput;

public class Magazineservice {
	 public static void nbrMagazineup( String isbn) {
	       
	        List<Magazine> Livres = Magazinedao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	        	Magazine Livre = Magazinedao.getMagazineByCin(isbn);
	            //supp
	            supprimerMagazinec(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l+1);
	            	//ajout
	            	Magazinedao.addMagazine(Livre); 
	            } else {
	                System.out.println("CANNOT FIND livre !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 public static  void nbrMagazinedown( String isbn) {
	       
	        List<Magazine> Livres = Magazinedao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	        	Magazine Livre = Magazinedao.getMagazineByCin(isbn);
	            //supp
	            supprimerMagazinec(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l-1);
	            	//ajout
	            	Magazinedao.addMagazine(Livre); 
	            } else {
	                System.out.println("CANNOT FIND Magazine !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  Magazines  AT THE MOMENT !");
	        }
	}
	 
	 public static boolean existeMagazine(String isbn) {
	        
	        List<Magazine> Livres = Magazinedao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	        	Magazine Livre = Magazinedao.getMagazineByCin(isbn);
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
	 public static void afficherMagazine() {
	        String isbn;
	        List<Magazine> Livres = Magazinedao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            isbn = MainInput.scannid();
	            Magazine Livre = Magazinedao.getMagazineByCin(isbn);
	            if (Livre != null) {
	            	Magazinepresent.showMagazine(Livre);
	            } else {
	                System.out.println("CANNOT FIND  livre!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 
	 public static void afficherMagazinetitre() {
	        String titre;
	        List<Magazine> Livres = Magazinedao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            titre = MainInput.scanntitre();
	            List<Magazine> ls = new ArrayList<Magazine>();
	            ls = Magazinedao.getMagazineBytitre(titre);
	            if (ls != null) {
	            	Magazinepresent.showMagazines(ls);
	            } else {
	                System.out.println("CANNOT FIND Magazine!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  Magazines  AT THE MOMENT !");
	        }
	}
	 public static void ajouterMagazine() {
	        
	        //Livrepresente.showlivres();
	        
		 Magazine livre = MainInput.Magazine();
	        
		 Magazinedao.addMagazine(livre); //Adding the new engineer to the list of engineers
	    }

	public static void afficherMagazines() {
		
		Magazinepresent.showMagazines();
		
	}
public static void supprimerMagazine() {
		 
		 List<Magazine> alllivres = Magazinedao.getAll();
	        if (alllivres.isEmpty())
	            System.out.println("YOU DON'Y HAVE ANY livres AT THE MOMENT !");
	        else {
		 String cin =MainInput.scannid();
		 Magazine l =Magazinedao.getMagazineByCin( cin);
		 if(cin.equals(null)) {
			 System.out.println("Magazine non trouvable!!!");
		 }else {
			 Magazinepresent.showMagazine( l);
			 //Clientpresentation.showclient(c);
			 alllivres.removeIf(cl -> cl.getIdM().equals(cin)); // Lambda expression to avoid concurrent modification exception
			 Magazinedao.addListMagazines(alllivres);
          
		 }
		 
		 
		 
		 
	        } 
	 }
public static void supprimerMagazinec(Magazine cl) {
	 
	 List<Magazine> alllivres = Magazinedao.getAll();
  if (alllivres.isEmpty())
      System.out.println("YOU DON'Y HAVE ANY livres AT THE MOMENT !");
  else {
 	 //livre l =Livredao.getlivreByCin( cin);
		 //Clientpresentation.showclient(c);
		 alllivres.remove(cl); // Lambda expression to avoid concurrent modification exception
		 Magazinedao.addListMagazines(alllivres);
  }
  
	 }
	 
	 
	 
	 

}
