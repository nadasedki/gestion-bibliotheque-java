package dao_json;

	import java.io.FileNotFoundException;
	import java.io.FileReader;
	import java.io.FileWriter;
	import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.text.ParseException;
	//import java.text.ParseException;
	import java.util.ArrayList;
//import java.util.Date;
//import java.util.Date;
import java.util.List;
	
	import org.json.simple.JSONArray;
	import org.json.simple.JSONObject;
	import org.json.simple.parser.JSONParser;
	import org.json.simple.parser.ParseException;

import entites.Abonnement;



//import java.text.SimpleDateFormat;  
	
	
public class Abonnementdao {

	//static SimpleDateFormat formatter1=new SimpleDateFormat("dd/MM/yyyy");    
	 
	//static SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");  
	
	
		
		
		
		 
		public static Abonnement getAbonnementByCin(String cin){
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();



		        Abonnement l = new Abonnement();
		      

		        try(FileReader reader = new FileReader("src/jsonfiles/abonnements.json")) {
		            // Read JSON file
		            Object obj = jsonParser.parse(reader);

		            //list of condidats in JSON ARRAY Format
		            JSONArray AbonnementList = (JSONArray) obj;
		            for (Object c: AbonnementList){
		                JSONObject l1 = (JSONObject) c;
		                
		                if (cin.equals((String)l1.get("cin"))){
		                	l.setCin((String) l1.get("cin"));
		                	
								//Date dated=new SimpleDateFormat("dd/MM/yyyy").parse((String) (l1.get("date_debut")));
							
								//Date datef=new SimpleDateFormat("dd/MM/yyyy").parse((String) (l1.get("date_debut")));
							
		                
		                	
		                	//l.setDate_debut((Date)l1.get("date_debut"));
			                //l.setDate_fin((Date)l1.get("date_debut"))
		                	l.setDate_debut((String)l1.get("date_debut"));
			                l.setDate_fin((String)l1.get("date_debut"));
			                l.setPremium((String) l1.get("premium"));
			                l.setNbr_emprunte((long) l1.get("nbr_emprunte"));
		                	
		                	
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
		 
		 

		 
		 
		    public static void addAbonnement(Abonnement Abonnement){
		        //Retrieving the list of Engineers from the file, to append the new one
		        List<Abonnement> Abonnements  = null;
				
		         Abonnements  = getAll();
				
					
				
		        JSONArray AbonnementsList = castListToJSONArray(Abonnements);

		        //livre Object
		        JSONObject l1 = new JSONObject();
                
		        l1.put("cin" , Abonnement.getCin());
		       // String strDatedeb = formatter1.format(Abonnement.getDate_debut());  
	            //String strDatefin = formatter1.format(Abonnement.getDate_fin());  
		        l1.put("date_debut" ,Abonnement.getDate_debut());
		        l1.put("date_fin" ,Abonnement.getDate_fin());
	            //l1.put("date_debut" ,strDatedeb);
	            //l1.put("date_fin" ,strDatefin);
		        l1.put("nbr_emprunte",Abonnement.getNbr_emprunte());
		        l1.put("premium" ,Abonnement.getPremium());
		        
		        
	            
	           
	           


		        //Add l1 to list
	            AbonnementsList.add(l1);

		        //Write to JSON File
		        try (FileWriter file = new FileWriter("src/jsonfiles/abonnements.json")){
		            file.write(AbonnementsList.toJSONString());
		            file.flush();
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		    }


		@SuppressWarnings("unchecked")
		private static JSONArray castListToJSONArray(List<Abonnement> Abonnements) {
			 JSONArray AbonnementsList = new JSONArray();

		        for (Abonnement i: Abonnements){
		            JSONObject l1 = new JSONObject();
	                 
		            l1.put("cin" , i.getCin());
		           // String strDatedeb = formatter.format(i.getDate_debut());  
		           // String strDatefin = formatter.format(i.getDate_fin());  
			        l1.put("date_debut" ,i.getDate_debut());
			        l1.put("date_fin" ,i.getDate_fin());
			        l1.put("premium" ,i.getPremium());
			        l1.put("nbr_emprunte",i.getNbr_emprunte());
		           
		            
		            AbonnementsList.add(l1);
		        }
		        return AbonnementsList;
			
		}








		
		
		public static  List<Abonnement> getAll() {
			//@SuppressWarnings("unchecked")
		        //@SuppressWarnings("unchecked")
		        //JSON parser object to parse read file
		        JSONParser jsonParser = new JSONParser();

		        List<Abonnement> Abonnements = new ArrayList<Abonnement>();

		        try(FileReader reader = new FileReader("src/jsonfiles/abonnements.json")) {
		            // Read JSON file
		        	//Object obj = null;
					Object obj = jsonParser.parse(reader);
						
		               
						
						 
		            //list of engineers in JSON ARRAY Format
		            JSONArray AbonnementsList = (JSONArray) obj;

		            for ( Object Abonnement: AbonnementsList){
		                JSONObject l1 = (JSONObject) Abonnement;
		                Abonnement l = new Abonnement();
		                l.setDate_fin((String) l1.get("date_fin"));  
		               
		                //Date dated=new SimpleDateFormat("dd/MM/yyyy").parse((String) (l1.get("date_debut"))); 
	                	//Date datef= new SimpleDateFormat("dd/MM/yyyy").parse((String) (l1.get("date_debut")));
		                
	                	
	                	l.setDate_debut((String) l1.get("date_debut"));
	                	 l.setCin((String) l1.get("cin"));
	                	 l.setNbr_emprunte((long) l1.get("nbr_emprunte"));
		                l.setPremium((String) l1.get("premium"));
		               

		                
		                
		                
		                Abonnements.add(l);
		            }
		        } catch (FileNotFoundException e) {
		            e.printStackTrace();
		            System.out.printf("FILE NOT FOUND");
		        } catch (IOException e) {
		            e.printStackTrace();
		        
		        } catch (ParseException e) {
		              //e.printStackTrace();
		        	System.out.println("THERE ARE NO ACTUAL Abonnements");
		             }
					
				return Abonnements;
		    }
		    
		
		public static void addListAbonnements(List<Abonnement> Abonnements){
		    JSONArray AbonnementsList = castListToJSONArray(Abonnements);
		    //Write to JSON File
		    try (FileWriter file = new FileWriter("src/jsonfiles/abonnements.json")){
		        file.write(AbonnementsList.toJSONString());
		        file.flush();
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
		}
	}


