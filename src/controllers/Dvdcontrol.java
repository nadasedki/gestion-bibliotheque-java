package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;
import service.Dvdservice;
import service.Magazineservice;


public class Dvdcontrol {
	
	public static void dvdsmenu() {
String aboChoice;
		
		while (true){
			Mainpresentation.dvdsmenu();
			aboChoice = MainInput.BlacklistMenu();
		 switch (aboChoice){
         case "1": 
        	 System.out.println("1");
        	 Dvdservice.ajouterdvd();
             break;
         case "2": 
        	 System.out.println("2");
        	 Dvdservice.ajouterdvd();
        	 Dvdservice.supprimerdvd();
             break;
         case "3": 
        	 System.out.println("3");
        	 Dvdservice.supprimerdvd();
             break;
         case "4": 
        	 System.out.println("4");
        	 Dvdservice.afficherdvds();
             break;
         case "5": 
        	 System.out.println("5");
        	 dvdmenuaffich();
        	 
             break;
               
         default:
             System.out.println("*******fin*******");
             return;
     }}

	}
	
	public static void dvdmenuaffich() {
		
		String magazineChoice;
			
			while (true){
				Mainpresentation.magazinemenuaffich();
				magazineChoice = MainInput.affichMenu();
			 switch (magazineChoice){
		     case "1": 
		    	 System.out.println("1");
		    	 //Magazineservice.afficherMagazines();
		    	 //Magazineservice.afficherMagazine();
		    	 Dvdservice.afficherdvd();
		         break;
		     case "2": 
		    	 System.out.println("2");
		    	 Dvdservice.afficherdvdtitre();
		    	// Magazineservice.afficherMagazinetitre();
		         break;
		     case "3": 
		    	 System.out.println("3");
		    	
		         return;
		     
		 }}	
			
			
		}	
	
	
}
