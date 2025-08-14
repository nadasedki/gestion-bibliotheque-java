package entites;


import dao_json.Comptadao;

import presentation.Comptablepresente;


public class Comptableservice {
public static void updateComptablep() {
		
		Comptable c = Comptadao.getAll();
           long n=c.getSomme()+7;
           c.setSomme(n);
           Comptadao.addComptable(c);
           
           
            //if (c != null) {
            	//Comptablepresente.showComptable(c);
           /* } else {
                System.out.println("CANNOT FIND  Adonnement!");
            }*/
       
}
public static void updateComptable() {
		
		Comptable c = Comptadao.getAll();
           long n=c.getSomme()+5;
           c.setSomme(n);
            
           
           Comptadao.addComptable(c);
            //if (c != null) {
            	//Comptablepresente.showComptable(c);
           /* } else {
                System.out.println("CANNOT FIND  Adonnement!");
            }*/
       
}
	public static void afficherComptable() {
		
		Comptable c = Comptadao.getAll();
        
           
            
           
           
            //if (c != null) {
            	Comptablepresente.showComptable(c);
           /* } else {
                System.out.println("CANNOT FIND  Adonnement!");
            }*/
       
}
}
