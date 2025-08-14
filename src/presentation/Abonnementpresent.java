package presentation;

import java.util.List;

import dao_json.Abonnementdao;

import entites.Abonnement;

public class Abonnementpresent {
	
	
	
	 private static final int WIDTH = 30;
	  
	  public static void showAbonnement(Abonnement l) {
		  for (int i = 0; i < WIDTH + 1; i++)
              System.out.print("-"); 
      	
          System.out.print("-");
          System.out.print("\n");
          
          System.out.println("cin: " + l.getCin());
          System.out.println("date_debut " + l.getDate_debut());
          System.out.println("date_fin " + l.getDate_fin());
          System.out.println("premium " + l.getPremium());
         
          System.out.println();
          for (int i = 0; i < WIDTH + 1; i++)
              System.out.print("-");
          System.out.print("\n");  
		 }	 
	  
	  
	  
	 public static void showAbonnements(){
		 
	        List<Abonnement> Abonnements = null;
			
	        Abonnements = Abonnementdao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Abonnements.isEmpty()) {
	            System.out.println("***Les Abonnements***");
	            for (Abonnement l : Abonnements) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                
	                System.out.println("cin: " + l.getCin());
	                System.out.println("date_debut " + l.getDate_debut());
	                System.out.println("date_fin " + l.getDate_fin());
	                System.out.println("premium " + l.getPremium());
	               
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
}
