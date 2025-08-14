package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;
import service.Backlisteservice;


public class Blacklistcontrol {
	
	public static void Blacklistmenu() {
		String bChoice;
		
		while (true){
			Mainpresentation.blacklistmenu();
			bChoice = MainInput.BlacklistMenu();
		 switch (bChoice){
         case"1": 
        	 System.out.println("1");
        	 Backlisteservice.ajouterclient();
             break;
         case "2": 
        	 System.out.println("2");
        	 Backlisteservice.supprimerclient();
        	 Backlisteservice.ajouterclient();
             break;
         case "3": 
        	 System.out.println("3");
        	 Backlisteservice.supprimerclient();
             break;
         case "4": 
        	 System.out.println("4");
        	 Backlisteservice.afficherclients();
             break;
         case"5": 
        	 System.out.println("5");
        	 Backlisteservice.afficherclient();
             break;
               
         case"6":
             System.out.println("*******fin*******");
             return;
     }}

	}
}
