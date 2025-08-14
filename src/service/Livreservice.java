package service;

import java.util.ArrayList;
import java.util.List;

//import dao_json.Clientdao;
//import dao_json.Clientdao;
import dao_json.Livredao;
//import entites.Client;
//import entites.Client;
import entites.livre;
//import presentation.Clientpresentation;
//import presentation.Clientpresentation;
//import presentation.Livreinput;
import presentation.Livrepresente;
import presentation.MainInput;

public class Livreservice {

	 public static void nbrLivreup( String isbn) {
	       
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            livre Livre = Livredao.getlivreByCin(isbn);
	            //supp
	            supprimerlivrec(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l+1);
	            	//ajout
	            	Livredao.addlivre(Livre); 
	            } else {
	                System.out.println("CANNOT FIND livre !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 public static  void nbrLivredown( String isbn) {
	       
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            livre Livre = Livredao.getlivreByCin(isbn);
	            //supp
	            supprimerlivrec(Livre );
	            if (Livre != null) {
	            	 //Livrepresente.showlivre(Livre);
	            	long l=Livre.getNbrElem();
	            	Livre.setNbrElem(l-1);
	            	//ajout
	            	Livredao.addlivre(Livre); 
	            } else {
	                System.out.println("CANNOT FIND livre !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 
	 public static boolean existeLivre(String isbn) {
	        
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            //isbn = MainInput.scannid();
	            livre Livre = Livredao.getlivreByCin(isbn);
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
	 public static void afficherLivre() {
	        String isbn;
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            isbn = MainInput.scannid();
	            livre Livre = Livredao.getlivreByCin(isbn);
	            if (Livre != null) {
	            	 Livrepresente.showlivre(Livre);
	            } else {
	                System.out.println("CANNOT FIND  livre!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 
	 public static void afficherLivretitre() {
	        String titre;
	        List<livre> Livres = Livredao.getAll();
	        if (!Livres.isEmpty()) {
	           
	            
	            titre = MainInput.scanntitre();
	            List<livre> ls = new ArrayList<livre>();
	            ls = Livredao.getlivreBytitre(titre);
	            if (ls != null) {
	            	 Livrepresente.showlivres(ls);
	            } else {
	                System.out.println("CANNOT FIND  livre!");
	            }
	        }else {
	            System.out.println("THERE ARE NO  livres  AT THE MOMENT !");
	        }
	}
	 public static void ajouterlivre() {
	        
	        //Livrepresente.showlivres();
	        
	        livre livre = MainInput.livre();
	        
	        Livredao.addlivre(livre); //Adding the new engineer to the list of engineers
	    }

	public static void afficherlivres() {
		
		Livrepresente.showlivres();
		
	}
 public static void supprimerlivre() {
		 
		 List<livre> alllivres = Livredao.getAll();
	        if (alllivres.isEmpty())
	            System.out.println("YOU DON'Y HAVE ANY livres AT THE MOMENT !");
	        else {
		 String cin =MainInput.scannid();
		 livre l =Livredao.getlivreByCin( cin);
		 if(cin.equals(null)) {
			 System.out.println("livre non trouvable!!!");
		 }else {
			 Livrepresente.showlivre( l);
			 //Clientpresentation.showclient(c);
			 alllivres.removeIf(cl -> cl.getIsbn().equals(cin)); // Lambda expression to avoid concurrent modification exception
			 Livredao.addListlivres(alllivres);
             
		 }
		 
		 
		 
		 
	        } 
	 }
 public static void supprimerlivrec(livre cl) {
	 
	 List<livre> alllivres = Livredao.getAll();
     if (alllivres.isEmpty())
         System.out.println("YOU DON'Y HAVE ANY livres AT THE MOMENT !");
     else {
    	 //livre l =Livredao.getlivreByCin( cin);
		 //Clientpresentation.showclient(c);
		 alllivres.remove(cl); // Lambda expression to avoid concurrent modification exception
		 Livredao.addListlivres(alllivres);
     }
     
	 }
	 
	 
	 
	 

 }

