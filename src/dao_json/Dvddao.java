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

import entites.DvD;


public class Dvddao {
	
		public static DvD getdvdByCin(String isbn){
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();



		        DvD l = new DvD();
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/dvds.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray livreList = (JSONArray) obj;
		            for (Object c: livreList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (isbn.equals((String)l1.get("iddvd"))){
		                	
		 	                
		                	    l.setTitre((String) l1.get("Titre"));
				                l.setAnnee((long) l1.get("annee"));
				                l.setNbrElem((long) l1.get("nbrElem"));
				                l.setDevelopeur((String) l1.get("Developeur"));
				                l.setDescription((String) l1.get("description"));
				                l.setIdDvd((String) l1.get("iddvd"));
				                l.setEditeur((String) l1.get("editeur"));    
		 	               	
		                
		               
		               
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
		 
		 

		 
		 
		    public static void adddvd(DvD i){
		        //Retrieving the list of Engineers from the file, to append the new one
		        List<DvD> livres = getAll();
				
					
				
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				
		        JSONArray livresList = castListToJSONArray(livres);

		        //livre Object
		        JSONObject l1 = new JSONObject();

		        l1.put("Titre",i.getTitre());
	            l1.put("annee",i.getAnnee());
	            l1.put("nbrElem",i.getNbrElem());
	            l1.put("Developeur",i.getDevelopeur());
	            l1.put("description",i.getDescription());
	            l1.put("iddvd",i.getIdDvd());
	            l1.put("editeur",i.getEditeur());
	           


		        //Add l1 to list
		        livresList.add(l1);

		        //Write to JSON File
		        try (FileWriter file = new FileWriter("src/jsonfiles/dvds.json")){
		            file.write(livresList.toJSONString());
		            file.flush();
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }


		@SuppressWarnings("unchecked")
		private static JSONArray castListToJSONArray(List<DvD> livres) {
			 JSONArray liversList = new JSONArray();

		        for (DvD i: livres){
		            JSONObject l1 = new JSONObject();
		           
		            l1.put("Titre",i.getTitre());
		            l1.put("annee",i.getAnnee());
		            l1.put("nbrElem",i.getNbrElem());
		            l1.put("Developeur",i.getDevelopeur());
		            l1.put("description",i.getDescription());
		            l1.put("iddvd",i.getIdDvd());
		            l1.put("editeur",i.getEditeur());
		           
		            
		            
		            liversList.add(l1);
		        }
		        return liversList;
			
		}








		
		
		public static  List<DvD> getAll() {
			//@SuppressWarnings("unchecked")
		        //@SuppressWarnings("unchecked")
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();

		        List<DvD> livres = new ArrayList<DvD>();

		        try(FileReader reader = new FileReader("src/jsonfiles/dvds.json")) {
		            // Read JSON file
		        	//Object obj = null;
					Object obj = jsonParser.parse(reader);
						
		               
						
						 
		            //list of engineers in JSON ARRAY Format
		            JSONArray livresList = (JSONArray) obj;

		            for ( Object livret: livresList){
		                JSONObject l1 = (JSONObject) livret;
		                DvD l = new DvD();

		                l.setTitre((String) l1.get("Titre"));
		                l.setAnnee((long) l1.get("annee"));
		                l.setNbrElem((long) l1.get("nbrElem"));
		                l.setDevelopeur((String) l1.get("Developeur"));
		                l.setDescription((String) l1.get("description"));
		                l.setIdDvd((String) l1.get("iddvd"));
		                l.setEditeur((String) l1.get("editeur"));
		                
		                livres.add(l);
		            }
		        } catch (FileNotFoundException e) {
		            e.printStackTrace();
		            System.out.printf("FILE NOT FOUND");
		        } catch (IOException e) {
		            e.printStackTrace();
		        
		        } catch (ParseException e) {
		              //e.printStackTrace();
		        	System.out.println("THERE ARE NO ACTUAL dvds");
		             }
					
				return livres;
		    }
		public static void addListdvds(List<DvD> livres){
		    JSONArray livresList = castListToJSONArray(livres);
		    //Write to JSON File
		    try (FileWriter file = new FileWriter("src/jsonfiles/dvds.json")){
		        file.write(livresList.toJSONString());
		        file.flush();
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		}






















		
		public static  List<DvD> getdvdBytitre(String titre) {
			 JSONParser jsonParser = new JSONParser();


			 List<DvD> livres = new ArrayList<DvD>();
		        
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/dvds.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray livreList = (JSONArray) obj;
		            for (Object c: livreList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (titre.equals((String)l1.get("Titre"))){
		                	DvD l = new DvD();	
		                	 l.setTitre((String) l1.get("Titre"));
				                l.setAnnee((long) l1.get("annee"));
				                l.setNbrElem((long) l1.get("nbrElem"));
				                l.setDevelopeur((String) l1.get("Developeur"));
				                l.setDescription((String) l1.get("description"));
				                l.setIdDvd((String) l1.get("iddvd"));
				                l.setEditeur((String) l1.get("editeur"));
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
