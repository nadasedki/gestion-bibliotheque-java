package controllers;







import presentation.MainInput;
import presentation.Mainpresentation;



public class Maincontroller {
	public static void mainMenu() {
       String mainMenuChoice;


        while (true){
        	Mainpresentation.mainmenu();
            mainMenuChoice =MainInput.mainMenu();
        	//mainMenuChoice = MainInput.longcheck();
            switch (mainMenuChoice){
                case "1": //Condidat Section
                	Objcontrol.objmenu();
                    break;
                case "2": 
                	
                	Clientcontrol.clientmenu();
                    break;
                case "3": 
                	AbonnementControl.abonnementsmenu();
                  
                    break;
                case "4": 
                	EmpreintsControl.Empreintsmenu();
                    break;
                case "5":
                	Comptablecontrol.Comptablemenu();
                    break;
                case "6": 
                	Blacklistcontrol.Blacklistmenu();
                    break;
                
                default:
                    System.out.println("*******fin*******");
                    return;
            }
        }}}
	
	
	
	
	
	
	
	
	
	
	

	/*
	public static void mainMenu() {
        String mainMenuChoice;


        while (true){
            MainOutput.mainMenu();
            mainMenuChoice = MainInput.mainMenu();
            switch (mainMenuChoice){
                case "1": //Condidat Section
                    CondidatController.condidatMenu();
                    break;
                case "2": //Seance Section
                    //SeanceController.seanceMenu();
                    break;
                case "3": //Gestion du Flotte
                   // FlotteController.flotteMenu();
                    break;
                case "4": //Gestion des ingenieurs
                    //IngenieurController.ingenieureMenu();
                    break;
                case "5": //Gestion Des Salaires
                    //SalaireController.salaireMenu();
                    break;
                case "6": //EXIT
                    return;
                
            }
        }

	*/
	
	
	
	
	
	
	
	/*
	
	Scanner sc = new Scanner(System.in);
	do {
		Mainpresentation.objmenu();
	System.out.println("donnez votre choix ");
	try {
	v= sc.nextInt();
	}catch(InputMismatchException e) {
		v=4;
	}
	//Maincontroller.traitement(v);
	}while(v!=4);
	 sc.close();*/
	
	/*
	public static void objbiblio (int v){
		
		
		
	
	
	 switch(v){
	   
     case 1: 
         System.out.println("Gestion des livres, magazines, DVDs");
         	          
         break;
 
     case 2:
         System.out.println("Gestion des clients");
         
         break;
 
     case 3:
         System.out.println("Gestion d'un abonnement");
         break;
     case 4:
         System.out.println("Gestion des empreints");
         break;
     case 5:
         System.out.println("Gestion de l'aspect comptable");
         break;
         
     case 6:
         System.out.println("Gestion de la black list");
         break;
     
     default:
         System.out.println("*******fin*******");
         return;
 }}
	
	
	
	
	
	
	
	
	public static void traitement(int c) {
		int v =4;
		 switch(c){
		   
	       case 1: 
	           System.out.println("Gestion des livres, magazines, DVDs");
	           do {
	           v=Mainpresentation.objchoix();
	           objbiblio (v);
	           }while(v!=4);
	           break;
	   
	       case 2:
	           System.out.println("Gestion des clients");
	           
	           break;
	   
	       case 3:
	           System.out.println("Gestion d'un abonnement");
	           break;
	       case 4:
	           System.out.println("Gestion des empreints");
	           break;
	       case 5:
	           System.out.println("Gestion de l'aspect comptable");
	           break;
	           
	       case 6:
	           System.out.println("Gestion de la black list");
	           break;
	       
	       default:
	           System.out.println("*******fin*******");
	           return;
	   }}	
	
	
	
	
	
	
  public static void maincontroller() {
	  
	  
	     Mainpresentation.mainmenu();
	  	
	  

		 
  }
	
}
*/