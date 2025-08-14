package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;
import service.Abonnementservice;
import service.Clientservice;


public class Clientcontrol {

	public static void clientmenu() {
		String clientChoice;
		
		while (true){
			Mainpresentation.clientsmenu();
			clientChoice = MainInput.BlacklistMenu();
		 switch (clientChoice){
         case" 1": //Condidat Section
        	 Clientservice.ajouterclient();
        	 Abonnementservice.ajouterAdonnement();
             break;
         case "2": 
         	
        	 Clientservice.supprimerclient();
        	 Clientservice.ajouterclient();
             break;
         case "3": //Gestion du Flotte
        	 Clientservice.supprimerclient();
        	 Abonnementservice.supprimerAbonnement();
             break;
         case "4": //Gestion des ingenieurs
        	 Clientservice.afficherclients();
             break;
         case "5": //Gestion Des Salaires
        	 Clientservice.afficherclient();
             break;
         
         
         case "6":
             System.out.println("*******fin*******");
             return;
     }}

	
	
	
	
	
	}
}
