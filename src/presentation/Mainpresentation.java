package presentation;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Mainpresentation {
	
	
public static void mainmenu() {
	System.out.println("1_Gestion des livres, magazines, DVDs");
	System.out.println("2_Gestion des clients");
	System.out.println("3_Gestion d'un abonnement");
	System.out.println("4_Gestion des empreints ");
	System.out.println("5_Gestion de l'aspect comptable");
	System.out.println("6_Gestion de la black list ");
	System.out.println("7_Quitter");
	
}
//ajout, modification, suppression affichage liste et affichage individuel
public static void objmenu() {
	System.out.println("1_Gestion des livres");
	System.out.println("2_Gestion des magazines");
	System.out.println("3_Gestion des DVDs");
	System.out.println("4_retour au menu principal");
	
}
//ajout, modification, suppression affichage liste et affichage individuel
public static void clientsmenu() {
	System.out.println("1_ajout clients");
	System.out.println("2_modifier clients");
	System.out.println("3_supprimer client");
	System.out.println("4_affichage liste de clients ");
	System.out.println("5_affichage individuel d'un client ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void livremenu() {
	System.out.println("1_ajout livre");
	System.out.println("2_modifier livre");
	System.out.println("3_supprimer livre");
	System.out.println("4_affichage liste de livres ");
	System.out.println("5_affichage individuel d'un livre ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void magazinesmenu() {
	System.out.println("1_ajout magazine");
	System.out.println("2_modifier magazine");
	System.out.println("3_supprimer magazine");
	System.out.println("4_affichage liste de magazines ");
	System.out.println("5_affichage individuel d'une magazine ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void dvdsmenu() {
	System.out.println("1_ajout dvd");
	System.out.println("2_modifier dvd");
	System.out.println("3_supprimer dvd");
	System.out.println("4_affichage liste de dvd ");
	System.out.println("5_affichage individuel d'un dvd ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void abonnementsmenu() {
	System.out.println("1_ajout abonnement");
	System.out.println("2_modifier abonnement");
	System.out.println("3_supprimer abonnement");
	System.out.println("4_affichage liste de abonnement ");
	System.out.println("5_affichage individuel d'une abonnement ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void blacklistmenu() {
	System.out.println("1_ajout au blacklist");
	System.out.println("2_modifier blacklist");
	System.out.println("3_supprimer de blacklist");
	System.out.println("4_affichage blacklist ");
	System.out.println("5_affichage individuel d'un client de blacklist ");
	System.out.println("6_retour au menu principal");
	
	
}
public static void  empreintsmenu() {
	System.out.println("1_emprunter un element de bibliothèque");
	System.out.println("2_rendre un obj de biblio ");
	System.out.println("3_affichage liste des empreints ");
	System.out.println("4_affichage individuel d'une empreint ");
	System.out.println("5_retour au menu principal");
	
	
}
public static void emprenterobjmenu() {
	System.out.println("1_ un livre");
	System.out.println("2_ une magazine");
	System.out.println("3_ un DVD");
	System.out.println("4_retour au menu principal");
	
}
public static void  comptablemenu() {
	
	System.out.println("1_affichage");
	
	System.out.println("2_retour au menu principal");
	
	
}

 public static int objchoix() {
	int ch =4;
	Scanner sc = new Scanner(System.in);
	System.out.println("donnez votre choix ");
	try {
	ch= sc.nextInt();
	}catch(InputMismatchException e) {
		ch=4;
	}

	sc.close();
	 return ch;
 }
public static void livremenuaffich() {
	System.out.println("1_recherche par isbn");
	System.out.println("2_recherche par titre");
	System.out.println("3_retour au menu principal");
	
	
}
public static void magazinemenuaffich() {
	System.out.println("1_recherche par id magazine");
	System.out.println("2_recherche par titre");
	System.out.println("3_retour au menu principal");
	
}
public static void objempmenu() {
	System.out.println("1_emprunter des livres");
	System.out.println("2_emprunter des magazines");
	System.out.println("3_emprunter des DVDs");
	System.out.println("4_retour au menu principal");
	
	
}



/*
public static int mainchoix() {
int c = 0 ;

Scanner sc = new Scanner(System.in);

System.out.println("donnez votre choix ");
try {
c= sc.nextInt();
}catch(InputMismatchException e) {
	c=7;
}

sc.close();
return c ;
}
*/

 
}
