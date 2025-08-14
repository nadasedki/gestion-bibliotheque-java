package presentation;

//import java.text.ParseException;
//import java.util.ArrayList;
import java.util.List;
//import java.util.Scanner;

import dao_json.Livredao;
import entites.livre;

public class Livrepresente {
	  private static final int WIDTH = 30;
	  
	  public static void showlivre(livre l) {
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
          System.out.println("isbn " + l.getIsbn());
          System.out.println("nbrElem " + l.getNbrElem());
          System.out.println("editeur " + l.getEditeur());
          System.out.println("description " + l.getDescription());
       
          System.out.println();
          for (int i = 0; i < WIDTH + 1; i++)
              System.out.print("-");
          System.out.print("\n");
      } 
		  
	  
	  
	  
	 public static void showlivres(){
		 
	        List<livre> Livres = null;
			
				Livres = Livredao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Livres.isEmpty()) {
	            System.out.println("***Les Livres***");
	            for (livre l : Livres) {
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
	                System.out.println("isbn " + l.getIsbn());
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
	 
	 
	 public static void showlivres( List<livre> Livres){
		 
	       
			
				//Livres = Livredao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Livres.isEmpty()) {
	            System.out.println("***Les Livres***");
	            for (livre l : Livres) {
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
	                System.out.println("isbn " + l.getIsbn());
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
