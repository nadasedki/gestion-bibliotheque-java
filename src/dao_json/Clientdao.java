package dao_json;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import entites.Client;
//import entites.livre;

public class Clientdao {
	
	 public static Client getClientByCin(String cin){
	        //JSON parser object to parse read file
	        JSONParser jsonParser = new JSONParser();



	        Client Client = new Client();

	        try(FileReader reader = new FileReader("src/jsonfiles/clients.json")) {
	            // Read JSON file
	            Object obj = jsonParser.parse(reader);

	            
	            JSONArray ClientList = (JSONArray) obj;
	            for (Object c: ClientList){
	                JSONObject l1 = (JSONObject) c;
	                
	                if (cin==(String)l1.get("cin")){
	                	
	                	//See if the cin matches the object
	                	Client.setNom((String) l1.get("nom"));
	                	Client.setPrenom((String) l1.get("prenom"));
	                	Client.setCin((String) l1.get("cin"));
	                    
	                     
	                	Client.setDate_naissance((String) l1.get("date_naissance"));
	                    
	                	Client.setAdresse((String) l1.get("adresse"));
	                	Client.setN_telephone((long) l1.get("n_telephone"));
	                	
	                	Client.setPremium((String) l1.get("premium"));
	                    break;
	                }

	            }
	        } catch (FileNotFoundException e) {
	            //e.printStackTrace();
	            System.out.println("FILE NOT FOUND");
	        } catch (IOException e) {
	            e.printStackTrace();
	        } catch (ParseException e) {
//	            System.out.println("PROBLEM WITHIN THE JSON FILE! CHECK THE FORMAT! CANNOT PARSE THE FILE !");
	            //e.printStackTrace();
	        }
	        if (Client.getCin() != null)
	            return Client;
	        else
	            return null;
	    }
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@SuppressWarnings("unchecked")
	 
	
	
	
    public static void addclient(Client  client){
        //Retrieving the list of Engineers from the file, to append the new one
        List<Client> clients = null;
		
        clients = getAll();
		
			
		
        JSONArray clientsList = castListToJSONArray(clients);

        //livre Object
        JSONObject l1 = new JSONObject();

        l1.put("nom",client.getNom());
        l1.put("prenom",client.getPrenom());
        l1.put("cin",client.getCin());
        l1.put("date_naissance",client.getDate_naissance());
        l1.put("adresse",client.getAdresse());
        l1.put("n_telephone",client.getN_telephone());
        
        l1.put("premium",client.isPremium());


        //Add l1 to list
        clientsList.add(l1);

        //Write to JSON File
        try (FileWriter file = new FileWriter("src/jsonfiles/clients.json")){
            file.write(clientsList.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    
	}

@SuppressWarnings("unchecked")
private static JSONArray castListToJSONArray(List<Client> clients) {
	 JSONArray clientsList = new JSONArray();

        for (Client i: clients){
            JSONObject l1 = new JSONObject();
            /*private String nom;
        	private String prenom;
        	private double cin;
        	private String date_naissance;
        	private String adresse;
        	private double n_telephone;
        	private int nbr_emprunte;
        	private boolean premium;*/
            l1.put("nom",i.getNom());
            l1.put("prenom",i.getPrenom());
            l1.put("cin",i.getCin());
            l1.put("date_naissance",i.getDate_naissance());
            l1.put("adresse",i.getAdresse());
            l1.put("n_telephone",i.getN_telephone());
           
            l1.put("premium",i.isPremium());
            clientsList.add(l1);
        }
        return clientsList;
	
}









public static  List<Client> getAll() {
	//@SuppressWarnings("unchecked")
        //@SuppressWarnings("unchecked")
        //JSON parser object to parse read file
        JSONParser jsonParser = new JSONParser();

        List<Client> clients = new ArrayList<Client>();
        //clients=null;
        try(FileReader reader = new FileReader("src/jsonfiles/clients.json")) {
            // Read JSON file
        	//Object obj = null;
			Object obj = jsonParser.parse(reader);
				
               
				
				 
            //list of clients in JSON ARRAY Format
            JSONArray clientsList = (JSONArray) obj;

            for ( Object t: clientsList){
                JSONObject l1 = (JSONObject) t;
                Client l = new Client();
                /*private String nom;
            	private String prenom;
            	private double cin;
            	private String date_naissance;
            	private String adresse;
            	private double n_telephone;
            	private int nbr_emprunte;
            	private boolean premium;*/

                l.setNom((String) l1.get("nom"));
                l.setPrenom((String) l1.get("prenom"));
                //l.setCin((long) l1.get("cin"));
                l.setCin((String) l1.get("cin"));
                
                l.setDate_naissance((String) l1.get("date_naissance"));
               
                l.setAdresse((String) l1.get("adresse"));
                l.setN_telephone((long) l1.get("n_telephone"));
               
                l.setPremium((String) l1.get("premium"));
                
                clients.add(l);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.printf("FILE NOT FOUND");
        } catch (IOException e) {
            e.printStackTrace();
        
        } catch (ParseException e) {
              //e.printStackTrace();
        	System.out.println("THERE ARE NO ACTUAL clients");
             }
			
		return clients;
    }



//@SuppressWarnings("unchecked")
/**
 * Add a list of engineers to the file (db)
 * */
public static void addListClients(List<Client> Clients){
    JSONArray ClientsList = castListToJSONArray(Clients);
    //Write to JSON File
    try (FileWriter file = new FileWriter("src/jsonfiles/clients.json")){
        file.write(ClientsList.toJSONString());
        file.flush();
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}
