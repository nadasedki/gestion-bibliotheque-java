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
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


import entites.Empreint;
public class Empreintdao {
	/*
	public static Empreint getEmpreintByCin(String cin) {
		   //JSON parser object to parse read file
     JSONParser jsonParser = new JSONParser();



     Empreint l = new Empreint();

     try(FileReader reader = new FileReader("src/jsonfiles/empreint.json")) {
         // Read JSON file
         Object obj = jsonParser.parse(reader);

         
         JSONArray ClientList = (JSONArray) obj;
         for (Object c: ClientList){
             JSONObject l1 = (JSONObject) c;
             
             if (cin==(String)l1.get("cin")){
             	
             	//See if the cin matches the object
             	
             	l.setCin((String) l1.get("cin"));
	                l.setDate_retour((String) l1.get("date_retour"));
	                l.setDate_emp((String) l1.get("date_emp"));
	                //l.setRendu((String) l1.get("rendu"));
	                l.setId((String) l1.get("id"));
                  
             	
                 break;
             }

         }
     } catch (FileNotFoundException e) {
         //e.printStackTrace();
         System.out.println("FILE NOT FOUND");
     } catch (IOException e) {
         e.printStackTrace();
     } catch (ParseException e) {
//         System.out.println("PROBLEM WITHIN THE JSON FILE! CHECK THE FORMAT! CANNOT PARSE THE FILE !");
         //e.printStackTrace();
     }
     if (l.getCin() != null)
         return l;
     else
         return null;
	}
		*/
		
		
		 public static Empreint getEmpreintByCin1(String isbn,String cin){
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();



		        Empreint l = new Empreint();
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/emprients.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray EmpreintList = (JSONArray) obj;
		            for (Object c: EmpreintList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (cin.equals((String)l1.get("cin"))&&cin.equals((String)l1.get("cin"))){
		                	
		                	l.setCin((String) l1.get("cin"));
			                l.setDate_retour((String) l1.get("date_retour"));
			                l.setDate_emp((String) l1.get("date_emp"));
			                l.setElement((String) l1.get("element"));
			                l.setId((String) l1.get("id"));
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
		 
		 

		 
		 
		    public static void addEmpreint(Empreint Empreint){
		        //Retrieving the list of Engineers from the file, to append the new one
		        List<Empreint> Empreints = getAll();
				
					
				
					// TODO Auto-generated catch block
					//e1.printStackTrace();
				
		        JSONArray EmpreintsList = castListToJSONArray(Empreints);

		        //livre Object
		        JSONObject l1 = new JSONObject();
		        
		        l1.put("cin",Empreint.getCin());
	            l1.put("date_retour",Empreint.getDate_retour());
	            l1.put("date_emp",Empreint.getDate_emp());
	            l1.put("element",Empreint.getElement());
	            l1.put("id",Empreint.getId());
	            

		        //Add l1 to list
	            EmpreintsList.add(l1);

		        //Write to JSON File
		        try (FileWriter file = new FileWriter("src/jsonfiles/emprients.json")){
		            file.write(EmpreintsList.toJSONString());
		            file.flush();
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }


		@SuppressWarnings("unchecked")
		private static JSONArray castListToJSONArray(List<Empreint> Empreints) {
			 JSONArray EmpreintsList = new JSONArray();

		        for (Empreint Empreint: Empreints){
		            JSONObject l1 = new JSONObject();
		            l1.put("cin",Empreint.getCin());
		            l1.put("date_retour",Empreint.getDate_retour());
		            l1.put("date_emp",Empreint.getDate_emp());
		            l1.put("element",Empreint.getElement());
		            l1.put("id",Empreint.getId());
		            
		            EmpreintsList.add(l1);
		        }
		        return EmpreintsList;
			
		}








		
		public static  List<Empreint> getAll() {
			//@SuppressWarnings("unchecked")
		        //@SuppressWarnings("unchecked")
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();

		        List<Empreint> livres = new ArrayList<Empreint>();

		        try(FileReader reader = new FileReader("src/jsonfiles/emprients.json")) {
		            // Read JSON file
		        	//Object obj = null;
					Object obj = jsonParser.parse(reader);
						
		               
						
						 
		            //list of engineers in JSON ARRAY Format
		            JSONArray EmpreintsList = (JSONArray) obj;

		            for ( Object Empreint: EmpreintsList){
		                JSONObject l1 = (JSONObject) Empreint;
		                Empreint l = new Empreint();
/*private String cin;
	private String date_emp;
	private String date_retour;
	private String rendu;
	private String id ;*/
		                l.setCin((String) l1.get("cin"));
		                l.setDate_retour((String) l1.get("date_retour"));
		                l.setDate_emp((String) l1.get("date_emp"));
		                l.setElement((String) l1.get("element"));
		                
		                l.setId((String) l1.get("id"));
		                
		                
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
		public static void addListEmpreints(List<Empreint> Empreints){
		    JSONArray EmpreintsList = castListToJSONArray(Empreints);
		    //Write to JSON File
		    try (FileWriter file = new FileWriter("src/jsonfiles/emprients.json")){
		        file.write(EmpreintsList.toJSONString());
		        file.flush();
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		}






















		
	}

	
	
	
	
	
	

