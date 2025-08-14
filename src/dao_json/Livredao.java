package dao_json;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
//import java.text.ParseException;
//import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
//import java.util.UUID;
//import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


//import entites.Client;
import entites.livre;
public class Livredao {
	@SuppressWarnings("unchecked")
	public static  List<livre> getlivreBytitre(String titre) {
		 JSONParser jsonParser = new JSONParser();


		 List<livre> livres = new ArrayList<livre>();
	        
	      

	        try(FileReader reader = new FileReader("src/jsonfiles/livres.json")) {
	            // Read JSON file
	            Object obj = jsonParser.parse(reader);

	            //list of condidats in JSON ARRAY Format
	            JSONArray livreList = (JSONArray) obj;
	            for (Object c: livreList){
	                JSONObject l1 = (JSONObject) c;
	                
	                if (titre.equals((String)l1.get("Titre"))){
	                	livre l = new livre();	
	                l.setTitre((String) l1.get("Titre"));
	                l.setAnnee((long) l1.get("annee"));
	                l.setNbrElem((long) l1.get("nbrElem"));
	                l.setPage((long) l1.get("page"));
	                l.setDescription((String) l1.get("description"));
	                l.setIsbn((String) l1.get("isbn"));
	                l.setEditeur((String) l1.get("editeur"));
	                l.setAuteurs((List<String>) l1.get("Auteurs"));
	                l.setType((String) l1.get("type"));
	                	//See if the cin matches the object
	                	livres.add(l);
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
	        return livres;
	    
		
}
	
	
	 @SuppressWarnings("unchecked")
	public static livre getlivreByCin(String isbn){
	        //JSON parser object to parse read file
	        JSONParser jsonParser = new JSONParser();



	        livre l = new livre();
	      

	        try(FileReader reader = new FileReader("src/jsonfiles/livres.json")) {
	            // Read JSON file
	            Object obj = jsonParser.parse(reader);

	            //list of condidats in JSON ARRAY Format
	            JSONArray livreList = (JSONArray) obj;
	            for (Object c: livreList){
	                JSONObject l1 = (JSONObject) c;
	                
	                if (isbn.equals((String)l1.get("isbn"))){
	                	
	                l.setTitre((String) l1.get("Titre"));
	                l.setAnnee((long) l1.get("annee"));
	                l.setNbrElem((long) l1.get("nbrElem"));
	                l.setPage((long) l1.get("page"));
	                l.setDescription((String) l1.get("description"));
	                l.setIsbn((String) l1.get("isbn"));
	                l.setEditeur((String) l1.get("editeur"));
	                l.setAuteurs((List<String>) l1.get("Auteurs"));
	                l.setType((String) l1.get("type"));
	                	//See if the cin matches the object
	                	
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
	        return l;
	    }
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	 @SuppressWarnings("unchecked")
	 
	 

	 
	 
	    public static void addlivre(livre livre){
	        //Retrieving the list of Engineers from the file, to append the new one
	        List<livre> livres = getAll();
			
				
			
				// TODO Auto-generated catch block
				//e1.printStackTrace();
			
	        JSONArray livresList = castListToJSONArray(livres);

	        //livre Object
	        JSONObject l1 = new JSONObject();

	        l1.put("Titre",livre.getTitre());
            l1.put("annee",livre.getAnnee());
            l1.put("nbrElem",livre.getNbrElem());
            l1.put("page",livre.getPage());
            l1.put("description",livre.getDescription());
            l1.put("isbn",livre.getIsbn());
            l1.put("editeur",livre.getEditeur());
            l1.put("Auteurs",livre.getAuteurs());
            List<String> Auteurs = new ArrayList<>(); //converting a list of dates into a list of strings
            for (String ld: livre.getAuteurs()){
            	Auteurs.add(ld.toString());
            }
            l1.put("Auteurs",Auteurs);
            l1.put("type",livre.getType());


	        //Add l1 to list
	        livresList.add(l1);

	        //Write to JSON File
	        try (FileWriter file = new FileWriter("src/jsonfiles/livres.json")){
	            file.write(livresList.toJSONString());
	            file.flush();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }


	@SuppressWarnings("unchecked")
	private static JSONArray castListToJSONArray(List<livre> livres) {
		 JSONArray liversList = new JSONArray();

	        for (livre i: livres){
	            JSONObject l1 = new JSONObject();
                 
	            l1.put("Titre",i.getTitre());
	            l1.put("annee",i.getAnnee());
	            l1.put("nbrElem",i.getNbrElem());
	            l1.put("page",i.getPage());
	            l1.put("description",i.getDescription());
	            l1.put("isbn",i.getIsbn());
	            l1.put("editeur",i.getEditeur());
	            l1.put("Auteurs",i.getAuteurs());
	            List<String> Auteurs = new ArrayList<>(); //converting a list of dates into a list of strings
	            for (String ld: i.getAuteurs()){
	            	Auteurs.add(ld.toString());
	            }
	            l1.put("Auteurs",Auteurs);
	            l1.put("type",i.getType());
	            liversList.add(l1);
	        }
	        return liversList;
		
	}








	
	@SuppressWarnings("unchecked")
	public static  List<livre> getAll() {
		//@SuppressWarnings("unchecked")
	        //@SuppressWarnings("unchecked")
	        //JSON parser object to parse read file
	        JSONParser jsonParser = new JSONParser();

	        List<livre> livres = new ArrayList<livre>();

	        try(FileReader reader = new FileReader("src/jsonfiles/livres.json")) {
	            // Read JSON file
	        	//Object obj = null;
				Object obj = jsonParser.parse(reader);
					
	               
					
					 
	            //list of engineers in JSON ARRAY Format
	            JSONArray livresList = (JSONArray) obj;

	            for ( Object livret: livresList){
	                JSONObject l1 = (JSONObject) livret;
	                livre l = new livre();

	                l.setTitre((String) l1.get("Titre"));
	                l.setAnnee((long) l1.get("annee"));
	                l.setNbrElem((long) l1.get("nbrElem"));
	                l.setPage((long) l1.get("page"));
	                l.setDescription((String) l1.get("description"));
	                l.setIsbn((String) l1.get("isbn"));
	                l.setEditeur((String) l1.get("editeur"));
	                l.setAuteurs((List<String>) l1.get("Auteurs"));
	                l.setType((String) l1.get("type"));
	                
	                livres.add(l);
	            }
	        } catch (FileNotFoundException e) {
	            e.printStackTrace();
	            System.out.printf("FILE NOT FOUND");
	        } catch (IOException e) {
	            e.printStackTrace();
	        
	        } catch (ParseException e) {
	              //e.printStackTrace();
	        	System.out.println("THERE ARE NO ACTUAL books");
	             }
				
			return livres;
	    }
	public static void addListlivres(List<livre> livres){
	    JSONArray livresList = castListToJSONArray(livres);
	    //Write to JSON File
	    try (FileWriter file = new FileWriter("src/jsonfiles/livres.json")){
	        file.write(livresList.toJSONString());
	        file.flush();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}






















	

}
