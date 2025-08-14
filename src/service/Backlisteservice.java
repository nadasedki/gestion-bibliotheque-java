package service;

import java.util.ArrayList;
import java.util.List;

import dao_json.Blacklistedao;
//import dao_json.Clientdao;
import entites.Client;
import entites.Comptableservice;
import presentation.Clientpresentation;
import presentation.MainInput;

public class Backlisteservice {

	public static void ajouterclient() {
		System.out.println("yooo");
		 //List<Client> clients = new ArrayList<Client>();
		 //clients =null;
		 //clients =  Clientdao.getAll();
		 System.out.println(" **** list clients *****");
		 Clientservice.afficherclients();
		
		 //Clientpresentation.showclientspar(clients );
		 String cin =MainInput.donnezcin();
		 boolean v = Clientservice.clientExistsWithCin(cin);
		 boolean f = clientExistsWithCin(  cin);
		 if(v) {
		 if (!f) {
		   Client  client=Clientservice.getclientByCin(cin);
	        
		  Blacklistedao.addclient(client);
		 }else {
			 System.out.println(" le  client est deja dans la blacklist ");
		 }
		 }else {
			 System.out.println("no clients with this cin");
			 
		 }
		 
	    }

	public static void afficherclients() {
		List<Client> clients = new ArrayList<Client>();
		clients =Blacklistedao.getAll();
		if(clients!= null) {
		System.out.println(" ***la blacklist ***");
		Clientpresentation.showclientspar(clients);
		}else {
			System.out.println("list est vide!!");
		}
}
	

	
	 public static boolean clientExistsWithCin(String  cin){
	        List<Client> clients = Blacklistedao.getAll();
	        for (Client i: clients){
	            if (i.getCin().equals(cin))
	                return true;
	        }
	        return false;
	    }

	 public static Client getclientByCin(String cin){
	        List<Client> Clients = Blacklistedao.getAll();
	        for (Client i: Clients){
	            if (i.getCin().equals(cin))
	            { return i;
	               }
	        }
	        return null;
	    }
	 
	 public static void afficherclient() {
		 String cin;
	        List<Client> Clients = Blacklistedao.getAll();
	        if (!Clients.isEmpty()) {
	           
	            
	            cin = MainInput.donnezcin();
	            Client Client = getclientByCin(cin);
	            if (Client != null) {
	            	 Clientpresentation.showclient(Client);
	            } else {
	                System.out.println("CANNOT FIND  Client !");
	            }
	        }else {
	            System.out.println("THERE ARE NO  Clients  AT THE MOMENT !");
	        }
	}
	 
	 
	 
	 
	 
	 
	 public static void supprimerclient() {
		 
		 List<Client> allClients = Blacklistedao.getAll();
	        if (allClients.isEmpty()) {
	            System.out.println("YOU DON'Y HAVE ANY Clients AT THE MOMENT !");}
	        else {
		 String cin =MainInput.donnezcin();
		 if(clientExistsWithCin( cin)) {
		 Client c =Blacklistedao.getClientByCin( cin);
		 if(cin.equals(null)) {
			 System.out.println("client non trouvable!!!");
		 }else {
			 
			 Clientpresentation.showclient(c);
			 //penalite
			 System.out.println(" le client a payee  5 dt comme pénalité");
			 Comptableservice.updateComptable();
			 allClients.removeIf(cl -> cl.getCin().equals(cin)); // Lambda expression to avoid concurrent modification exception
			 Blacklistedao.addListClients(allClients);
            
		 }
		 
		 
		 
		 
	        }else {
	       	 System.out.println(" there is no client with this cin !!");
	        } 
	 }
	 
	 }

	 }
