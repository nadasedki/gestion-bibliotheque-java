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

import entites.Magazine;



public class Magazinedao {
	 @SuppressWarnings("unchecked")
		public static Magazine getMagazineByCin(String isbn){
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();



		        Magazine l = new Magazine();
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/magazine.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray livreList = (JSONArray) obj;
		            for (Object c: livreList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (isbn.equals((String)l1.get("idm"))){
		                	
		                l.setTitre((String) l1.get("Titre"));
		                l.setAnnee((long) l1.get("annee"));
		                l.setNbrElem((long) l1.get("nbrElem"));
		                l.setPage((long) l1.get("page"));
		                l.setDescription((String) l1.get("description"));
		                
		                l.setIdM((String) l1.get("idm"));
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
//		            System.out.println("PROBLEM WITHIN THE JSON FILE! CHECK THE FORMAT! CANNOT PARSE THE FILE !");
		            //e.printStackTrace();
		        }
		        return l;
		    }
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		 @SuppressWarnings("unchecked")
		 
		 

		 
		 
		    public static void addMagazine(Magazine Magazine){
		        //Retrieving the list of Engineers from the file, to append the new one
		        List<Magazine> livres = getAll();
				
					
				
					
				
		        JSONArray livresList = castListToJSONArray(livres);

		        //livre Object
		        JSONObject l1 = new JSONObject();

		        l1.put("Titre",Magazine.getTitre());
	            l1.put("annee",Magazine.getAnnee());
	            l1.put("nbrElem",Magazine.getNbrElem());
	            l1.put("page",Magazine.getPage());
	            l1.put("description",Magazine.getDescription());
	            l1.put("idm",Magazine.getIdM());
	            l1.put("editeur",Magazine.getEditeur());
	            l1.put("Auteurs",Magazine.getAuteurs());
	            List<String> Auteurs = new ArrayList<>(); //converting a list of dates into a list of strings
	            for (String ld: Magazine.getAuteurs()){
	            	Auteurs.add(ld.toString());
	            }
	            l1.put("Auteurs",Auteurs);
	            l1.put("type",Magazine.getType());


		        //Add l1 to list
		        livresList.add(l1);

		        //Write to JSON File
		        try (FileWriter file = new FileWriter("src/jsonfiles/magazine.json")){
		            file.write(livresList.toJSONString());
		            file.flush();
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }


		@SuppressWarnings("unchecked")
		private static JSONArray castListToJSONArray(List<Magazine> livres) {
			 JSONArray liversList = new JSONArray();

		        for (Magazine i: livres){
		            JSONObject l1 = new JSONObject();
	                 
		            l1.put("Titre",i.getTitre());
		            l1.put("annee",i.getAnnee());
		            l1.put("nbrElem",i.getNbrElem());
		            l1.put("page",i.getPage());
		            l1.put("description",i.getDescription());
		            l1.put("idm",i.getIdM());
		            l1.put("editeur",i.getEditeur());
		            l1.put("Auteurs",i.getAuteurs());
		            List<String> Auteurs = new ArrayList<String>(); //converting a list of dates into a list of strings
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
		public static  List<Magazine> getAll() {
			//@SuppressWarnings("unchecked")
		        //@SuppressWarnings("unchecked")
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();

		        List<Magazine> livres = new ArrayList<Magazine>();

		        try(FileReader reader = new FileReader("src/jsonfiles/magazine.json")) {
		            // Read JSON file
		        	//Object obj = null;
					Object obj = jsonParser.parse(reader);
						
		               
						
						 
		            //list of engineers in JSON ARRAY Format
		            JSONArray livresList = (JSONArray) obj;

		            for ( Object livret: livresList){
		                JSONObject l1 = (JSONObject) livret;
		                Magazine l = new Magazine();

		                l.setTitre((String) l1.get("Titre"));
		                l.setAnnee((long) l1.get("annee"));
		                l.setNbrElem((long) l1.get("nbrElem"));
		                l.setPage((long) l1.get("page"));
		                l.setDescription((String) l1.get("description"));
		                l.setIdM((String) l1.get("idm"));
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
		public static void addListMagazines(List<Magazine> livres){
		    JSONArray livresList = castListToJSONArray(livres);
		    //Write to JSON File
		    try (FileWriter file = new FileWriter("src/jsonfiles/magazine.json")){
		        file.write(livresList.toJSONString());
		        file.flush();
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		@SuppressWarnings("unchecked")
		public static  List<Magazine> getMagazineBytitre(String titre) {
			 JSONParser jsonParser = new JSONParser();


			 List<Magazine> livres = new ArrayList<Magazine>();
		        
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/magazine.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray livreList = (JSONArray) obj;
		            for (Object c: livreList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (titre.equals((String)l1.get("Titre"))){
		                	Magazine l = new Magazine();	
		                l.setTitre((String) l1.get("Titre"));
		                l.setAnnee((long) l1.get("annee"));
		                l.setNbrElem((long) l1.get("nbrElem"));
		                l.setPage((long) l1.get("page"));
		                l.setDescription((String) l1.get("description"));
		                l.setIdM((String) l1.get("idm"));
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
//		            System.out.println("PROBLEM WITHIN THE JSON FILE! CHECK THE FORMAT! CANNOT PARSE THE FILE !");
		            //e.printStackTrace();
		        }
		        return livres;
		    
			
	}
}
