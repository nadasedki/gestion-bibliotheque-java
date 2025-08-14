package presentation;

import java.util.List;

import dao_json.Clientdao;

import entites.Client;


public class Clientpresentation {
	 private static final int WIDTH = 30;
	  
	 public static void showclient(Client l) {
		//System.out.println(client);  
		 for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-"); 
     	if(l!=null) {
         System.out.print("-");
         System.out.print("\n");
        /* l1.put("nom",i.getNom());
         l1.put("prenom",i.getPrenom());
         l1.put("cin",i.getCin());
         l1.put("date_naissance",i.getDate_naissance());
         l1.put("adresse",i.getAdresse());
         l1.put("n_telephone",i.getN_telephone());
         l1.put("nbr_emprunte",i.getNbr_emprunte());
         l1.put("premium",i.isPremium());*/
         System.out.println( "nom: "+l.getNom());	               	          
         System.out.println("prenom: "+l.getPrenom());
         System.out.println("cin: "+l.getCin());
         System.out.println("date_naissance: "+l.getDate_naissance());
         System.out.println("adresse: "+l.getAdresse());
         System.out.println("n_telephone: "+l.getN_telephone());
         //System.out.println("nbr_emprunte: "+l.getNbr_emprunte());
         System.out.println("premium: "+l.isPremium());
      
         System.out.println();
         for (int i = 0; i < WIDTH + 1; i++)
             System.out.print("-");
         System.out.print("\n");
     	}else {}
     	System.out.println("no client ");
     }
	 
	  
	  
	 public static void showclients(){
		 
	        List<Client> clients = null;
			
				clients = Clientdao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!clients.isEmpty()) {
	            System.out.println("***Les clients***");
	            for (Client l : clients) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	               /* l1.put("nom",i.getNom());
	                l1.put("prenom",i.getPrenom());
	                l1.put("cin",i.getCin());
	                l1.put("date_naissance",i.getDate_naissance());
	                l1.put("adresse",i.getAdresse());
	                l1.put("n_telephone",i.getN_telephone());
	                l1.put("nbr_emprunte",i.getNbr_emprunte());
	                l1.put("premium",i.isPremium());*/
	                System.out.println( "nom: "+l.getNom());	               	          
	                System.out.println("prenom: "+l.getPrenom());
	                System.out.println("cin: "+l.getCin());
	                System.out.println("date_naissance: "+l.getDate_naissance());
	                System.out.println("adresse: "+l.getAdresse());
	                System.out.println("n_telephone: "+l.getN_telephone());
	                //System.out.println("nbr_emprunte: "+l.getNbr_emprunte());
	                System.out.println("premium: "+l.isPremium());
	             
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
	 public static void showclientspar( List<Client> clients){
		 
	        //List<Client> clients = null;
			
				//clients = Clientdao.getAll();
			
				// TODO Auto-generated catch block
				
			
	        if (!clients.isEmpty()) {
	            System.out.println("***Les clients***");
	            for (Client l : clients) {
	            	for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-"); 
	            	
	                System.out.print("-");
	                System.out.print("\n");
	               /* l1.put("nom",i.getNom());
	                l1.put("prenom",i.getPrenom());
	                l1.put("cin",i.getCin());
	                l1.put("date_naissance",i.getDate_naissance());
	                l1.put("adresse",i.getAdresse());
	                l1.put("n_telephone",i.getN_telephone());
	                l1.put("nbr_emprunte",i.getNbr_emprunte());
	                l1.put("premium",i.isPremium());*/
	                System.out.println( "nom: "+l.getNom());	               	          
	                System.out.println("prenom: "+l.getPrenom());
	                System.out.println("cin: "+l.getCin());
	                System.out.println("date_naissance: "+l.getDate_naissance());
	                System.out.println("adresse: "+l.getAdresse());
	                System.out.println("n_telephone: "+l.getN_telephone());
	                //System.out.println("nbr_emprunte: "+l.getNbr_emprunte());
	                System.out.println("premium: "+l.isPremium());
	             
	                System.out.println();
	                for (int i = 0; i < WIDTH + 1; i++)
	                    System.out.print("-");
	                System.out.print("\n");
	            }
	        }
	    }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}


