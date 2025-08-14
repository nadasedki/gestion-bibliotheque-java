package controllers;

import presentation.Abonnementpresent;
import presentation.MainInput;
import presentation.Mainpresentation;
import service.Abonnementservice;

public class AbonnementControl {

	
	public static void abonnementsmenu() {
		String aboChoice;
		
		while (true){
			Mainpresentation.abonnementsmenu();
			aboChoice = MainInput.BlacklistMenu();
		 switch (aboChoice){
         case "1": 
        	 System.out.println("1");
        	 Abonnementservice.ajouterAdonnement();
             break;
         case "2": 
        	 System.out.println("2");
        	 Abonnementservice.ajouterAdonnement();
        	 Abonnementservice.supprimerAbonnement();
             break;
         case "3": 
        	 System.out.println("3");
        	 Abonnementservice.supprimerAbonnement();
             break;
         case "4": 
        	 System.out.println("4");
        	// Abonnementservice.afficherAdonnements();
        	 Abonnementpresent.showAbonnements();
             break;
         case "5": 
        	 System.out.println("5");
        	 Abonnementservice.afficherAdonnement();
             break;
               
         default:
             System.out.println("*******fin*******");
             return;
     }}

	}

}
