package controllers;

import entites.Comptableservice;
import presentation.MainInput;
import presentation.Mainpresentation;

public class Comptablecontrol {

	public static void Comptablemenu() {
		String empChoice;
		
		while (true){
			Mainpresentation.comptablemenu();
			empChoice = MainInput.ComptableMenu();
		 switch (empChoice){
         case "1": 
        	 System.out.println("1");
        	 Comptableservice.afficherComptable();
        	 //Comptableservice.updateComptablep();
             break;
        
        
               
         default:
             System.out.println("*******fin*******");
             return;
     }}

	}
}
