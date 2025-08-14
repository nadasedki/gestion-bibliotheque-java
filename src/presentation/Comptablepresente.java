package presentation;

import entites.Comptable;

public class Comptablepresente {

	 private static final int WIDTH = 30;
	  
	  public static void showComptable(Comptable l) {
		  for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-"); 
     	
         System.out.print("-");
         System.out.print("\n");
         
         System.out.println(" total : " + l.getSomme());
        
         System.out.println();
         for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-");
         System.out.print("\n");  
		 }	 
	  
}
