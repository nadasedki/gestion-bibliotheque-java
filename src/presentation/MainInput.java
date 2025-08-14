package presentation;
import java.text.ParseException;
import java.text.SimpleDateFormat; 
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.Date;
import entites.Client;
import entites.Comptableservice;
import entites.DateManipulateur;
import entites.DvD;
import entites.Empreint;
import entites.Magazine;
//import entites.Date;
import entites.livre;

//import service.Abonnementservice;
//import java.util.Calendar;
import entites.Abonnement;
public class MainInput {
	static SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy");    
	 
	   
	private static final Scanner scanner = new Scanner(System.in);
   // private static boolean exceptionThrowed = true;
	
	
	public static long longcheck() {
		String userInput ;
		long r;
		boolean excp ;
	 do {    
	        
	            //System.out.println("Please enter a number: ");
	           // Scanner input = new Scanner(System.in);
	            userInput = scanner.next();
	            excp =isNumeric(userInput);
	          System.out.println("donnez un nombre svp!!");
	    }while(!excp);
	 r=Long.parseLong(userInput);
	 
	 return  r;
	 
	}
	public static boolean isNumeric(String str) {
	    if (str == null) {
	        return false;
	    }
	    int sz = str.length();
	    for (int i = 0; i < sz; i++) {
	        if (Character.isDigit(str.charAt(i)) == false) {
	            return false;
	        }
	    }
	    return true;
	}/*
	public static boolean isNumeric(String strNum) {
	    if (strNum == null) {
	        return false;
	    }
	    try {
	        double d = Double.parseDouble(strNum);
	        long v =(long) d;
	    } catch (NumberFormatException nfe) {
	        return false;
	    }
	    return true;
	}*/
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	public static int mainMenu(){
		//boolean exceptionThrowed ;
	
		int c;
		
            	
            	//**************
            	
            	//System.out.println("! donnez votre choix !");
            	//boolean s  =scanner.hasNextInt();
            	//if(s) {
               // c = scanner.nextInt();
            	
                c = longcheck();
                //exceptionThrowed = false;
            	//} else {  
            		//exceptionThrowed = true;
            	
          
		return c;
	}*/

	
	/*
	public static int mainMenu(){
		boolean exceptionThrowed ;
	
		int c =7;
		do {
			exceptionThrowed = true;
            try {
            	
            	//**************
            	
            	System.out.println("! donnez votre choix !");
            	//boolean s  =scanner.hasNextInt();
            	//if(s) {
                c = scanner.nextInt();
            	
               // c = longcheck();
                exceptionThrowed = false;
            	//} else {  
            		//exceptionThrowed = true;
            	}
            //}
            catch (InputMismatchException e){
            	exceptionThrowed =true;
                System.out.println("! INVALID INPUT !");
                System.out.println("donnez votre choix ");
                return 7;
                   
            }
            
        }while ( exceptionThrowed);
		return c;
	}
	
*/ 
	 private static boolean exceptionThrowed = true;

	
	
	
	public static String mainMenu(){

    String choice = "";
    System.out.println("YOUR OPTION IS: ");
    do {
        exceptionThrowed = false;
        try {
            choice = scanner.nextLine();
            if (!InputCheker.validMainMenuChoice(choice)){
                System.out.println("! PLEASE ENTER A VALID CHOICE !");
                System.out.println("YOUR OPTION IS: ");
            }
        }catch (InputMismatchException e){
            System.out.println("! INVALID INPUT !");
            System.out.println("YOUR OPTION IS: ");
            exceptionThrowed = true;
        }
    }while ( (exceptionThrowed) || !InputCheker.validMainMenuChoice(choice));
    return choice;
}
	
	
	
	public static String EmpreintMenu(){

	    String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validEmpreintMenuChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validEmpreintMenuChoice(choice));
	    return choice;
	}
	
	
	public static String BlacklistMenu(){

	    String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validBlacklistMenuChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validBlacklistMenuChoice(choice));
	    return choice;
	}
	
	
	public static String ComptableMenu(){

	    String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validComptableMenuChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validComptableMenuChoice(choice));
	    return choice;
	}
	public static String affichMenu(){

	    String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validaffichMenuChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validaffichMenuChoice(choice));
	    return choice;
	}
	
	public static String ObjcontrolMenu(){

	    String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validObjcontrolMenuChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validObjcontrolMenuChoice(choice));
	    return choice;
	}
	
	
	
	
	
    public static livre livre(){
		  //@SuppressWarnings({ })
		List<String> aut= new ArrayList<String>();
		  
		  System.out.println("donnez nbr auteur ");
       long au= longcheck();
		 
        for (int i =0;i<au;i++) {
        System.out.println("donnez Auteur: ");
        String ae= scanner.next();
        aut.add(ae);
        }
        
        System.out.println("donnez annee ");
        int a= scanner.nextInt();
        System.out.println("donnez titre " );
        String ti= scanner.next(); 
        System.out.println("donnez type " );
        String t= scanner.next();
        System.out.println("donnez page " );
        long p= longcheck();
       
        System.out.println("donnez nbrElem " );
        long n= longcheck();
        System.out.println("donnez editeur " );
        String e= scanner.next();
        System.out.println("donnez isbn " );
        String isbn= scanner.next();
        System.out.println("donnez description ");
        String d= scanner.next();
       
	       
	        
        
	      
	        entites.livre livre= new livre( n ,a ,d ,ti ,e ,aut , t , p ,isbn);
	        livre.toString();
			return livre;
			
	    }
    
    
    
    public static Client client(){
		  
	  System.out.println("donnez nom ");
      String n= scanner.next();
      System.out.println("donnez prenom ");
      String p= scanner.next();
     
      
      
      
      System.out.println("donnez cin ");
      String c= scanner.next();
      System.out.println("donnez date de naissance " );
      String t= scanner.next();
      System.out.println("donnez adresse " );
      String a= scanner.next();
     
      System.out.println("donnez n telephone " );
      long tel= longcheck();
      System.out.println("premium ? true/false" );
      
      String pr= scanner.next();
      //long em;
     
      /*
      if(em==5) {
    	  pr="true";
      }else {
    	  pr="false";
      }
      /*
      boolean pr=false;
      
      boolean e= scanner.hasNextBoolean();
      do {
    	  e= scanner.hasNextBoolean();  
      if (e) {
    	  
    	   pr= scanner.nextBoolean();
      }
      }while(!e);
     */
	        //sc.close();
	        
      
	        // Initialize the engineer as not available and haven't worked yet. May be changed manually later
	        //Ingenieur ingenieur = new Ingenieur(cin,lastName,firstName,0,0);
	       
	        entites.Client client= new Client( n ,p ,c,t ,a,tel ,pr);
	        client.toString();
			return client;
			
	    }
    public static  Abonnement  Abonnement(){
    	/*private int cin;
    	private Date date_debut;
    	private Date date_fin;
    	private boolean premium;*/
  	  System.out.println("donnez cin ");
  	  String n= scanner.next();
        
        Date d=new Date();
        System.out.println(d);
        DateManipulateur dm = new DateManipulateur();
        Date df=dm.addDays(d,30);
        System.out.println(df);
        //formatter1 = new SimpleDateFormat("dd MMMM yyyy");  
       // strDate = formatter.format(date); 
        String strDatedeb = formatter1.format(d);  
        String strDatefin = formatter1.format(df);
        
        Date f =df;
        try {
			f=formatter1.parse(strDatedeb);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println(f);
        System.out.println(strDatedeb);
        System.out.println(strDatefin );
        System.out.println("est premium ? true/false" );
        String pr=scanner.next();
        
        if (pr.equals("true")) {
        	Comptableservice.updateComptablep();
        }else {
        	Comptableservice.updateComptable();
        }
        long em;
        if(pr=="true") {
      	  em=5;
        }else {
      	   em=3;
        }
        
        
  	        // Initialize the engineer as not available and haven't worked yet. May be changed manually later
  	        //Ingenieur ingenieur = new Ingenieur(cin,lastName,firstName,0,0);
  	       
  	        entites. Abonnement  Abonnement= new  Abonnement( n ,strDatedeb,strDatefin,pr ,em);
  	               Abonnement.toString();
  	      
  			return  Abonnement;
  			
  	    }
    
    
    
    public static String scancin() {
    	System.out.println("donnez n° cin  " );
    	String n= scanner.next();
        return n;
    }
    
    
    public static String scannid() {
    	System.out.println("donnez obj id :pour livre isbn magazine id magazine ,dvd id dvd  " );
    	String n= scanner.next();
        return n;
    }
    public static long scanncin() {
    	System.out.println("donnez  cin " );
        long n= longcheck();
        return n;
    }
	     /*   
	        
	        Scanner sc = new Scanner(System.in);
			do {
				Maincontroller.maincontroller();
			System.out.println("donnez votre choix ");
			try {
			c= sc.nextInt();
			}catch(InputMismatchException e) {
				c=7;
			}
    /**
     * Input user's choice from the 'Main Menu'
     *//*
    public static String mainMenu(){

        String choice = "";
        System.out.println("YOUR OPTION IS: ");
        do {
            exceptionThrowed = false;
            try {
                choice = scanner.nextLine();
                if (!InputCheker.validMainMenuChoice(choice)){
                    System.out.println("! PLEASE ENTER A VALID CHOICE !");
                    System.out.println("YOUR OPTION IS: ");
                }
            }catch (InputMismatchException e){
                System.out.println("! INVALID INPUT !");
                System.out.println("YOUR OPTION IS: ");
                exceptionThrowed = true;
            }
        }while ( (exceptionThrowed) || !InputCheker.validMainMenuChoice(choice));
        return choice;
    }

    /**
     * used as a small time separator when navigating between departments
     * 
    public static String pause(){
        System.out.println("Press Any key to Continue");
        String pause = scanner.nextLine();
        return pause;
    }
	*/


	public static Empreint Emprientlivre() {
		
		System.out.println("donnez cin ");
	  	String n= scanner.next();
	  	String s =scannid();
        Date d=new Date();
        
        DateManipulateur dm = new DateManipulateur();
        Date df=dm.addDays(d,14);
        String strDatedeb = formatter1.format(d);  
        String strDatefin = formatter1.format(df); 
        String e="livre"; 
        Empreint Emprient= new Empreint(n,strDatedeb,strDatefin,s,e);
		return Emprient;
	}
	
public static Empreint Emprientdvd() {
		
		System.out.println("donnez cin ");
	  	String n= scanner.next();
	  	String s =scannid();
        Date d=new Date();
        
        DateManipulateur dm = new DateManipulateur();
        Date df=dm.addDays(d,14);
        String strDatedeb = formatter1.format(d);  
        String strDatefin = formatter1.format(df); 
        String e="dvd"; 
        Empreint Emprient= new Empreint(n,strDatedeb,strDatefin,s,e);
		return Emprient;
	}
public static Empreint Emprientmagazine() {
	
	System.out.println("donnez cin ");
  	String n= scanner.next();
  	String s =scannid();
    Date d=new Date();
    
    DateManipulateur dm = new DateManipulateur();
    Date df=dm.addDays(d,14);
    String strDatedeb = formatter1.format(d);  
    String strDatefin = formatter1.format(df); 
    String e="magazine"; 
    Empreint Emprient= new Empreint(n,strDatedeb,strDatefin,s,e);
	return Emprient;
}
public static String scanelem() {
	String n;
	do {
	System.out.println("donnez type d'element 'livre', 'dvd' ou 'magazine': ");
  	n = scanner.next();
  	}while(!n.equals("livre")&&!n.equals("dvd")&&!n.equals("magazine"));
	return n;
}
public static Magazine Magazine() {
	List<String> aut= new ArrayList<String>();
	  
	  System.out.println("donnez nbr auteur ");
 long au= longcheck();
	 
  for (int i =0;i<au;i++) {
  System.out.println("donnez Auteur: ");
  String ae= scanner.next();
  aut.add(ae);
  }
  
  System.out.println("donnez annee ");
  long a= longcheck();
  System.out.println("donnez type " );
  String t= scanner.next();
  System.out.println("donnez titre " );
  System.out.println("donnez id magazine " );
  String isbn= scanner.next();
  String ti= scanner.next();
  System.out.println("donnez page " );
  long p= longcheck();
 
  System.out.println("donnez nbrElem " );
  long n= longcheck();
  System.out.println("donnez editeur " );
  String e= scanner.next();
  System.out.println("donnez description ");
  String d= scanner.next();
  
     
      
  //(int nbrElem ,int annee ,String description ,String titre ,String editeur  ,
			// List<String> auteurs , String type , int page ,String idm);
    
      entites.Magazine Magazine= new Magazine( n ,a ,d ,ti ,e ,aut , t , p ,isbn);
      Magazine.toString();
		return Magazine;
}
public static DvD dvd() {
	
	  
	 
	 


System.out.println("donnez annee ");
long a= longcheck();

System.out.println("donnez titre " );
String ti= scanner.next();
System.out.println("donnez id dvd " );
String isbn= scanner.next();

System.out.println("donnez nbrElem " );
long n= longcheck();
System.out.println("donnez editeur " );
String e= scanner.next();

System.out.println("donnez description ");
String d= scanner.next();
System.out.println("donnez developeur ");
String p= scanner.next();

   
    

//int nbrElem, int annee, String description, String titre, String editeur,String developeur,String iddvd 
    entites.DvD Magazine= new DvD( n ,a ,d ,ti ,e  , p ,isbn);
    Magazine.toString();
		return Magazine;
}
public static String scanntitre() {
	System.out.println("donnez Titre :  " );
	String n= scanner.next();
    return n;
}
public static String affichMenue() {
	 String choice = "";
	    System.out.println("YOUR OPTION IS: ");
	    do {
	        exceptionThrowed = false;
	        try {
	            choice = scanner.nextLine();
	            if (!InputCheker.validaffichMenueChoice(choice)){
	                System.out.println("! PLEASE ENTER A VALID CHOICE !");
	                System.out.println("YOUR OPTION IS: ");
	            }
	        }catch (InputMismatchException e){
	            System.out.println("! INVALID INPUT !");
	            System.out.println("YOUR OPTION IS: ");
	            exceptionThrowed = true;
	        }
	    }while ( (exceptionThrowed) || !InputCheker.validaffichMenueChoice(choice));
	    return choice;
}
public static String donnezcin() {
	System.out.println("donnez cin :  " );
	String n= scanner.next();
    return n;
}	
	
	
	
	
	
	
	
	
	
	
	
}
