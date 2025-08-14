package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;
import service.Livreservice;

public class Livrecontrol {
	public static void livremenu() {
		String livreChoice;
		
		while (true){
			Mainpresentation.livremenu();
			livreChoice = MainInput.BlacklistMenu();
		 switch (livreChoice){
         case "1": 
        	 System.out.println("1");
        	 Livreservice.ajouterlivre();
             break;
         case "2": 
        	 System.out.println("2");
        	 //livremenuaffich();
        	 Livreservice.supprimerlivre();
        	 Livreservice.ajouterlivre();
             break;
         case "3": 
        	 System.out.println("3");
        	 Livreservice.supprimerlivre();
             break;
         case "4": 
        	 System.out.println("4");
        	 Livreservice.afficherlivres();
             break;
         case "5": 
        	 System.out.println("5");
        	 livremenuaffich();
             break;
               
         case "6":
             System.out.println("*******fin*******");
             return;
     }}

	
	
	
	
	
	}
	public static void livremenuaffich() {
		
String livreChoice;
		
		while (true){
			Mainpresentation.livremenuaffich();
			livreChoice = MainInput.affichMenu();
		 switch (livreChoice){
         case "1": 
        	 System.out.println("1");
        	 Livreservice.afficherLivre();
             break;
         case "2": 
        	 System.out.println("2");
        	
        	 Livreservice.afficherLivretitre();
             break;
         case "3": 
        	 System.out.println("3");
        	
             return;
         
     }}	
		
		
	}
}
