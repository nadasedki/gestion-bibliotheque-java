package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;

import service.Magazineservice;

public class Magazinecontrol {

	
	
	public static void magazinemenu() {
		String magazineChoice;
		
		while (true){
			Mainpresentation.magazinesmenu();
			magazineChoice = MainInput.BlacklistMenu();
		 switch (magazineChoice){
         case "1": 
        	 System.out.println("1");
        	 Magazineservice.ajouterMagazine();
             break;
         case "2": 
        	 System.out.println("2");
        	 Magazineservice.supprimerMagazine();
        	 Magazineservice.ajouterMagazine();
         	
             break;
         case "3": 
        	 System.out.println("3");
        	 Magazineservice.supprimerMagazine();
             break;
         case "4": 
        	 System.out.println("4");
        	 Magazineservice.afficherMagazines();
             break;
         case "5": 
        	 System.out.println("5");
        	 magazinemenuaffich();
             break;
               
         default:
             System.out.println("*******fin*******");
             return;
     }}

	
	
	
	
	
	}
	







public static void magazinemenuaffich() {
	
String magazineChoice;
	
	while (true){
		Mainpresentation.magazinemenuaffich();
		magazineChoice = MainInput.affichMenu();
	 switch (magazineChoice){
     case "1": 
    	 System.out.println("1");
    	 //Magazineservice.afficherMagazines();
    	 Magazineservice.afficherMagazine();
         break;
     case "2": 
    	 System.out.println("2");
    	
    	 Magazineservice.afficherMagazinetitre();
         break;
     case "3": 
    	 System.out.println("3");
    	
         return;
     
 }}	
	
	
}
}
