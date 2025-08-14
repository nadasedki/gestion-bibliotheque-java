package presentation;

import java.util.List;

import dao_json.Dvddao;

import entites.DvD;


public class Dvdpresent {
	 private static final int WIDTH = 30;
	  
	  public static void showdvd(DvD l) {
		  for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-"); 
     	
         System.out.print("-");
         System.out.print("\n");
         System.out.println("titre: " + l.getTitre());
         
         
         System.out.println("annee " + l.getAnnee());
         
         System.out.println("developeur" + l.getDevelopeur());
         System.out.println("id dvd " + l.getIdDvd());
         System.out.println("nbrElem " + l.getNbrElem());
         System.out.println("editeur " + l.getEditeur());
         System.out.println("description " + l.getDescription());
      
         System.out.println();
         for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-");
         System.out.print("\n");
     } 
		  
	  
	  
	  
	 public static void showdvds(){
		 
	        List<DvD> Livres = null;
			
				Livres = Dvddao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Livres.isEmpty()) {
	            System.out.println("***Les DvDs***");
	            for (DvD l : Livres) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                System.out.println("titre: " + l.getTitre());
	                
	                
	                System.out.println("annee " + l.getAnnee());
	                
	                System.out.println("developeur" + l.getDevelopeur());
	                System.out.println("id dvd " + l.getIdDvd());
	                System.out.println("nbrElem " + l.getNbrElem());
	                System.out.println("editeur " + l.getEditeur());
	                System.out.println("description " + l.getDescription());
	             
	             
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
	 
	 
	 public static void showdvds( List<DvD> Livres){
		 
	       
			
				
				
			
	        if (!Livres.isEmpty()) {
	            System.out.println("***Les DvDs***");
	            for (DvD l : Livres) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                System.out.println("titre: " + l.getTitre());
	                
	                
	                System.out.println("annee " + l.getAnnee());
	                
	                System.out.println("developeur" + l.getDevelopeur());
	                System.out.println("id dvd " + l.getIdDvd());
	                System.out.println("nbrElem " + l.getNbrElem());
	                System.out.println("editeur " + l.getEditeur());
	                System.out.println("description " + l.getDescription());
	             
	             
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
}
