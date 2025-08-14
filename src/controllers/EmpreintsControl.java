package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;
import service.Dvdservice;
import service.Emprientservice;
import service.Livreservice;
import service.Magazineservice;


public class EmpreintsControl {

	
	public static void Empreintsmenu() {
		String empChoice;
		
		while (true){
			Mainpresentation.empreintsmenu();
			empChoice = MainInput.EmpreintMenu();
		 switch (empChoice){
         case "1": 
        	 System.out.println("1");
        	 Empreintsmenuajout();
        	 
             break;
         case "2": 
        	 System.out.println("2");
        	 Emprientservice.supprimerEmprient();
             break;
         case "3": 
        	 System.out.println("3");
        	 Emprientservice.afficherEmprients();
             break;
         case "4": 
        	 System.out.println("4");
        	 Emprientservice.afficherEmprient();
             break;
        
               
         case "5":
             System.out.println("*******fin*******");
             return;
     }}

	}
	
	public static void Empreintsmenuajout() {
		
		String livreChoice;
				
				while (true){
					Mainpresentation.objempmenu();
					livreChoice = MainInput.affichMenue();
				 switch (livreChoice){
		         case "1": 
		        	 System.out.println("1");
		        	 Livreservice.afficherlivres();
		        	 Emprientservice.ajouterEmprientlivre();
		             break;
		         case "2": 
		        	 System.out.println("2");
		        	//une magazine
		        	 Magazineservice.afficherMagazines();
		        	 Emprientservice.ajouterEmprientmagazine();
		             break;
		         case "3": 
			        	 System.out.println("3");
			        	 Dvdservice.afficherdvds();
			        	 Emprientservice.ajouterEmprientdvd(); 	
			         
			         break;
		         case "4": 
		        	 System.out.println("4");
		        	
		             return;
		         
		     }}	
	}
	
}
