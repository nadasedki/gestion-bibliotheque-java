package controllers;

import presentation.MainInput;
import presentation.Mainpresentation;

public class Objcontrol {
	public static void objmenu() {
	String objChoice;
		
		while (true){
			Mainpresentation.objmenu();
			objChoice = MainInput.ObjcontrolMenu();
		 switch (objChoice){
         case "1": 
        	 Livrecontrol.livremenu();
             break;
         case "2": 
        	 Magazinecontrol.magazinemenu();
         	//Clientcontrol.clientmenu();
             break;
         case "3": 
        	 Dvdcontrol.dvdsmenu();
             break;
         
         
         
         default:
             System.out.println("*******fin*******");
             return;
     }}

	
	
	
	
	
	}
}
