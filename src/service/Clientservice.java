package service;

import java.util.List;

import dao_json.Clientdao;

import entites.Client;

import presentation.Clientpresentation;

import presentation.MainInput;

public class Clientservice {
	 public static void ajouterclient() {
	        
		 Clientpresentation.showclients();
	        
	        Client client = MainInput.client();
	        
	        Clientdao.addclient(client); //Adding the new engineer to the list of engineers
	    }

	public static void afficherclients() {
		
		Clientpresentation.showclients();
		
}
	public static void afficherclientsrendu() {
		
			
		 List<Client> clients=Emprientservice.afficherEmprientsrendu();
		 System.out.println("*******liste de client qui doit rendre aujourd'hui******");
		 Clientpresentation.showclientspar(clients);
	}
	//Clientpresentation.showclients();
	

	
	 public static boolean clientExistsWithCin(String  cin){
	        List<Client> clients = Clientdao.getAll();
	        for (Client i: clients){
	            if (i.getCin().equals(cin))
	                return true;
	        }
	        return false;
	    }

	 public static Client getclientByCin(String cin){
	        List<Client> Clients = Clientdao.getAll();
	        for (Client i: Clients){
	            if (i.getCin().equals(cin))
	            { return i;
	               }
	        }
	        return null;
	    }
	 
	 public static void afficherclient() {
		 String cin;
	        List<Client> Clients = Clientdao.getAll();
	        if (!Clients.isEmpty()) {
	           
	            
	            cin = MainInput.scannid();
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
		 
		 List<Client> allClients = Clientdao.getAll();
	        if (allClients.isEmpty())
	            System.out.println("YOU DON'Y HAVE ANY Clients AT THE MOMENT !");
	        else {
		 String cin =MainInput.scannid();
		 Client c =Clientdao.getClientByCin( cin);
		 if(cin.equals(null)) {
			 System.out.println("client non trouvable!!!");
		 }else {
			 
			 Clientpresentation.showclient(c);
			 allClients.removeIf(cl -> cl.getCin().equals(cin)); // Lambda expression to avoid concurrent modification exception
			 Clientdao.addListClients(allClients);
             
		 }
		 
		 
		 
		 
	        } 
	 }
	 }
