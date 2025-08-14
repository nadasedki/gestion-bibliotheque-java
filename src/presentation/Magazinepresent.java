package presentation;

import java.util.List;


import dao_json.Magazinedao;
import entites.Magazine;


public class Magazinepresent {
	 private static final int WIDTH = 30;
	  
	  public static void showMagazine(Magazine l) {
		  for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-"); 
     	
         System.out.print("-");
         System.out.print("\n");
         System.out.println("titre: " + l.getTitre());
         
         for (String e : l.getAuteurs()) {
         System.out.println("Auteur: " + e);
         }
         System.out.println("annee " + l.getAnnee());
         System.out.println("type " + l.getType());
         System.out.println("page " + l.getPage());
         System.out.println("id Magazine " + l.getIdM());
         System.out.println("nbrElem " + l.getNbrElem());
         System.out.println("editeur " + l.getEditeur());
         System.out.println("description " + l.getDescription());
      
         System.out.println();
         for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-");
         System.out.print("\n");
     } 
		  
	  
	  
	  
	 public static void showMagazines(){
		 
	        List<Magazine> Magazines = null;
			
	        Magazines = Magazinedao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Magazines.isEmpty()) {
	            System.out.println("***Les Magazines***");
	            for (Magazine l : Magazines) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                System.out.println("titre: " + l.getTitre());
	                
	                for (String e : l.getAuteurs()) {
	                System.out.println("Auteur: " + e);
	                }
	                System.out.println("annee " + l.getAnnee());
	                System.out.println("type " + l.getType());
	                System.out.println("page " + l.getPage());
	                System.out.println("id Magazine " + l.getIdM());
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
	 
	 
	 public static void showMagazines( List<Magazine> Magazines){
		 
	       
			
				//Livres = Livredao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Magazines.isEmpty()) {
	            System.out.println("***Les Magazines***");
	            for (Magazine l : Magazines) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                System.out.println("titre: " + l.getTitre());
	                
	                for (String e : l.getAuteurs()) {
	                System.out.println("Auteur: " + e);
	                }
	                System.out.println("annee " + l.getAnnee());
	                System.out.println("type " + l.getType());
	                System.out.println("page " + l.getPage());
	                System.out.println("id Magazine " + l.getIdM());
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
