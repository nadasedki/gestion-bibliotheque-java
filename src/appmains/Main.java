package appmains;
//import java.util.Date;



import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import controllers.Maincontroller;
import service.Clientservice;

public class Main {

	
		
		
			 
			public static void main(String[] args) {
				SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy"); 
				String s ="22/04/2022";
				
				Date d = new Date();
				Date ds =new Date();
				try {
					ds = formatter1.parse(s);
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println(d);
				System.out.println(ds); 
				Clientservice.afficherclientsrendu();
				Maincontroller.mainMenu();
				/*int c = 0 ;
				
				Scanner sc = new Scanner(System.in);
				do {
					Maincontroller.maincontroller();
				System.out.println("donnez votre choix ");
				try {
				c= sc.nextInt();
				}catch(InputMismatchException e) {
					c=7;
				}
				Maincontroller.traitement(c);
				}while(c!=7);
				 sc.close();
				 */
			}

		


	}


