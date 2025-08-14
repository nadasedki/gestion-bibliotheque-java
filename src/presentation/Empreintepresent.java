package presentation;

import java.util.List;

import dao_json.Empreintdao;

import entites.Empreint;


public class Empreintepresent {
	 private static final int WIDTH = 30;
	  
	  public static void showEmpreint(Empreint l) {
		  for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-"); 
     	
         System.out.print("-");
         System.out.print("\n");
         //System.out.println("Cin: " + l.getCin());
         
        
         
         
         System.out.println("cin " + l.getCin());
         System.out.println("Date_retour " + l.getDate_retour());
         System.out.println("Date_empreint " + l.getDate_emp());
         //System.out.println("page " + l.isRendu());
         System.out.println("element: " + l.getElement());
         System.out.println("isbn " + l.getId());
        
      
         System.out.println();
         for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-");
         System.out.print("\n");
     } 
		  
	  
	  
	  
	 public static void showEmpreints(){
		 
	        List<Empreint> Empreints = null;
			
	        Empreints = Empreintdao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!Empreints.isEmpty()) {
	            System.out.println("***Les Empreints***");
	            for (Empreint  l : Empreints) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	                System.out.println("cin " + l.getCin());
	                System.out.println("Date_retour " + l.getDate_retour());
	                System.out.println("Date_empreint " + l.getDate_emp());
	                System.out.println("element: " + l.getElement());
	                System.out.println("Id " + l.getId());
	             
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
}
