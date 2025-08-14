package dao_json;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;



import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


import entites.Comptable;

public class Comptadao {

    @SuppressWarnings("unchecked")
	public static void addComptable(Comptable Comptable){
        //Retrieving the list of Engineers from the file, to append the new one
        //List<Abonnement> Abonnements = getAll();
    	//Comptable c = getAll();
			
		
			// TODO Auto-generated catch block
			//e1.printStackTrace();
		
        //JSONArray AbonnementsList = castListToJSONArray(Abonnements);

        //livre Object
        JSONObject l1 = new JSONObject();
        
        l1.put("somme" , Comptable.getSomme());
       
        
        
        
       
       


        //Add l1 to list
        //AbonnementsList.add(l1);

        //Write to JSON File
        try (FileWriter file = new FileWriter("src/jsonfiles/comptable.json")){
            file.write(l1.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	public static  Comptable getAll() {
		//@SuppressWarnings("unchecked")
	        //@SuppressWarnings("unchecked")
	        //JSON parser object to parse read file
	        JSONParser jsonParser = new JSONParser();

	        //List<Abonnement> Abonnements = new ArrayList<Abonnement>();
	        Comptable l = new Comptable();
	        try(FileReader reader = new FileReader("src/jsonfiles/comptable.json")) {
	            // Read JSON file
	        	//Object obj = null;
				Object obj = jsonParser.parse(reader);
					
	               
					
					 
	           
	                JSONObject l1 = (JSONObject) obj;
	                
	                l.setSomme(((long) l1.get("somme")));  
	               
	              
	                //  Abonnements.add(l);
	        } catch (FileNotFoundException e) {
	            e.printStackTrace();
	            System.out.printf("FILE NOT FOUND");
	        } catch (IOException e) {
	            e.printStackTrace();
	        
	        } catch (ParseException e) {
	              //e.printStackTrace();
	        	System.out.println("THERE ARE NO ACTUAL Comptable");
	             }
				
			
			return l;
	    }
}
