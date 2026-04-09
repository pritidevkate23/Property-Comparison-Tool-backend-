package org.techhub.helper;
import org.techhub.service.CityService;
import org.techhub.service.CityServiceImpl;
import org.techhub.service.LocationService;
import org.techhub.service.LocationServiceImpl;
import org.techhub.service.PropertyCategoryService;
import org.techhub.service.PropertyCategoryServiceImpl;
import org.techhub.model.Property;
import org.techhub.service.AmenityService;
import org.techhub.service.AmenityServiceImpl;
import org.techhub.service.PropertyService;
import org.techhub.service.PropertyServiceImpl;
import org.techhub.service.PropertyAmenitiesService;
import org.techhub.service.PropertyAmenitiesServiceImpl;
import org.techhub.service.TrainingService;
import org.techhub.service.TrainingServiceImpl;
import org.techhub.service.ComparisonHistoryService;
import org.techhub.service.ComparisonHistoryServiceImpl;
import java.util.*;

public class AdminHelper 
{
	public static void startWorking() 
	{
		do 
		{
			Scanner xyz = new Scanner(System.in);
			System.out.println("\n----------------------------------------------------------------------------------------------------------");
			System.out.println("\n------Admin Operation------");
			System.out.println("\nEnter your choice");
			System.out.println("1. Manage City Table.");
			System.out.println("2. Manage Location Table.");
			System.out.println("3. Manage Property Category Table.");
			System.out.println("4. Manage Amenity Master Table.");
			System.out.println("5. Manage Property Table");
			System.out.println("6. Manage Property–Amenities Mapping Table.");
			System.out.println("7. Manage ML Training Dataset.");
			System.out.println("8. Manage Comparison history.");
			System.out.println("9. Exist.");
			       
			int choice = xyz.nextInt();
			xyz.nextLine();
			
			System.out.println("\n----------------------------------------------------------------------------------------------------------\n");
			
			switch (choice)
			{
				   
			case 1:
				CityService cityService = new CityServiceImpl(xyz);
	
				int cityChoice = 0;
                do {
                    System.out.println("\n----- MANAGE CITY -----");
                    System.out.println("\n1. Add City");
                    System.out.println("2. Update City");
                    System.out.println("3. Delete City");
                    System.out.println("4. View All Cities");
                    System.out.println("5. Back");
                    System.out.print("Enter choice: ");
                    cityChoice = xyz.nextInt();

                    switch (cityChoice) 
                    {
    				
                        case 1: 
                        	System.out.println("\n--- Data In Table Cities ---");
            			    cityService.viewCity(); 
                        	    cityService.addCity(); 
                                break;
                                
                        case 2: 
                        	    cityService.updateCity(); 
                        	    break;
                        	    
                        case 3: 
                        	   cityService.deleteCity(); 
                        	   break;
                        	   
                        case 4: 
                        	   cityService.viewCity(); 
                        	   break;
                        	   
                        case 5: 
                        	   System.out.println("Back to Admin Menu"); 
                               break;
                               
                        default: 
                        	    System.out.println("Invalid Option!");
                    }

                } while (cityChoice != 5);
                break; 	

			case 2:
			    LocationService locationService = new LocationServiceImpl(xyz);
			    
			    int locChoice = 0;

			    do {
			        System.out.println("\n----- LOCATION MANAGEMENT -----");
			        System.out.println("1. Add Location");
			        System.out.println("2. Update Location");
			        System.out.println("3. Delete Location");
			        System.out.println("4. View All Locations");
			        System.out.println("5. Back");
			        System.out.print("Enter Choice: ");

			        locChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (locChoice) 
			        {
			            case 1:
			            	System.out.println("\n--- Data In Table Locations ---");
						    locationService.viewAllLocations();
			            	   locationService.addLocation(); 
			            	   break;
			            	   
			            case 2: 
			            	   locationService.updateLocation(); 
			            	   break;
			            	   
			            case 3: 
			            	   locationService.deleteLocation(); 
			            	   break;
			            	   
			            case 4: 
			            	   locationService.viewAllLocations(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back"); 
			            	   break;
			            	   
			            default: 
			            	    System.out.println("Invalid Choice!");
			        }
			    } while (locChoice != 5);

			    break;

				    
			case 3:
				
			    PropertyCategoryService categoryService = new PropertyCategoryServiceImpl(xyz);
			    int catChoice = 0;

			    do {
			        System.out.println("\n----- MANAGE PROPERTY CATEGORY -----");
			        System.out.println("\n1. Add Category");
			        System.out.println("2. Update Category");
			        System.out.println("3. Delete Category");
			        System.out.println("4. View All Categories");
			        System.out.println("5. Back");
			        System.out.print("Enter choice: ");
			        catChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (catChoice) {
			            case 1: 
			            	   categoryService.addCategory(); 
			            	   break;
			            	   
			            case 2: 
			            	   categoryService.updateCategory(); 
			            	   break;
			            	   
			            case 3: 
			            	   categoryService.deleteCategory(); 
			            	   break;
			            	   
			            case 4: 
			            	   categoryService.viewCategories(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back to Admin Menu"); 
			            	   break;
			            	   
			            default: System.out.println("Invalid Option!");
			        }

			    } while (catChoice != 5);
			    break;

			case 4:
			    AmenityService amenityService = new AmenityServiceImpl(xyz);
			    int aChoice = 0;

			    do {
			        System.out.println("\n----- AMENITY MASTER -----");
			        System.out.println("1. Add Amenity");
			        System.out.println("2. Update Amenity");
			        System.out.println("3. Delete Amenity");
			        System.out.println("4. View All Amenities");
			        System.out.println("5. Back");
			        System.out.print("Enter Choice: ");
			        aChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (aChoice) 
			        {
			            case 1: 
			            	   amenityService.addAmenity(); 
			            	   break;
			            	   
			            case 2: 
			            	   amenityService.updateAmenity(); 
			            	   break;
			            	   
			            case 3: 
			            	   amenityService.deleteAmenity(); 
			            	   break;
			            	   
			            case 4: 
			            	   amenityService.viewAllAmenities(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back to Admin Menu"); 
			            	   break;
			            	   
			            default: System.out.println("Invalid Option!");
			        }
			    } while (aChoice != 5);
			    break;
			    
		    case 5:
		    	   
		    	   PropertyService propertyService = new PropertyServiceImpl(xyz);
		    	   int propertyChoice = 0;

		    	do {
		    	    System.out.println("1. Add Property");
		    	    System.out.println("2. Update Property");
		    	    System.out.println("3. Delete Property");
		    	    System.out.println("4. View All Properties");
		    	    System.out.println("5. Back");
		    	    System.out.print("Enter choice: ");
		    	    propertyChoice = xyz.nextInt();
		    	    xyz.nextLine();

		    	    switch (propertyChoice) 
		    	    {
		    	        case 1:
		    	        	System.out.println("\n--- Data In Table Properties ---");
		    	        	propertyService.viewAllProperties();

		    	            propertyService.addProperty();
		    	            break;
		    	            
		    	        case 2:
		    	            propertyService.updateProperty();
		    	            break;
		    	            
		    	        case 3:
		    	            propertyService.deleteProperty();
		    	            break;
		    	            
		    	        case 4:
		    	            propertyService.viewAllProperties();
		    	            break;
		    	            
		    	        case 5:
		    	            System.out.println("Back to Admin Menu");
		    	            break;
		    	            
		    	        default:
		    	            System.out.println("Invalid Option");
		    	    }
		    	} while (propertyChoice != 5);
				    	
			case 6:
				PropertyAmenitiesService mapService = new PropertyAmenitiesServiceImpl(xyz);

			    int mapChoice = 0;
			    do {
			        System.out.println("\n----- PROPERTY-AMENITY MAPPING -----");
			        System.out.println("1. Add Mapping");
			        System.out.println("2. Update Mapping");
			        System.out.println("3. Delete Mapping");
			        System.out.println("4. View All Mappings");
			        System.out.println("5. Back");
			        System.out.print("Enter choice: ");
			        mapChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (mapChoice) 
			        {
			            case 1: 
			            	   mapService.addMapping(); 
			            	   break;
			            	   
			            case 2: 
			            	   mapService.updateMapping(); 
			            	   break;
			            	   
			            case 3:
			            	   mapService.deleteMapping(); 
			            	   break;
			            	   
			            case 4: 
			            	   mapService.viewAllMappings(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back to Admin Menu"); 
			            	   break;
			            	   
			            default: 
			            	    System.out.println("Invalid Option!");
			        }
			    } while (mapChoice != 5);

			    break;
			case 7:
				TrainingService trainingService = new TrainingServiceImpl(xyz);
			    int tChoice = 0;

			    do {
			        System.out.println("\n----- ML TRAINING DATASET -----");
			        System.out.println("1. Add Dataset");
			        System.out.println("2. Update Dataset");
			        System.out.println("3. Delete Dataset");
			        System.out.println("4. View All Dataset");
			        System.out.println("5. Back");
			        System.out.print("Enter Choice: ");
			        tChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (tChoice) {
			            case 1: 
			            	   trainingService.addDataset(); 
			            	   break;
			            	   
			            case 2: 
			            	   trainingService.updateDataset(); 
			            	   break;
			            	   
			            case 3: 
			            	   trainingService.deleteDataset(); 
			            	   break;
			            	   
			            case 4: 
			            	   trainingService.viewAllDataset(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back to Admin Menu"); 
			            	   break;
			            	   
			            default: 
			            	    System.out.println("Invalid Option!");
			        }
			    } while (tChoice != 5);
			    break;

			case 8:
			    ComparisonHistoryService historyService = new ComparisonHistoryServiceImpl(xyz);
			    int hChoice = 0;

			    do {
			        System.out.println("\n----- COMPARISON HISTORY -----");
			        System.out.println("1. Add History");
			        System.out.println("2. Update History");
			        System.out.println("3. Delete History");
			        System.out.println("4. View All History");
			        System.out.println("5. Back");
			        System.out.print("Enter Choice: ");
			        hChoice = xyz.nextInt();
			        xyz.nextLine();

			        switch (hChoice) {
			            case 1:

			            	   historyService.addHistory(); 
			            	   break;
			            	   
			            case 2: 
			            	   historyService.updateHistory(); 
			            	   break;
			            	   
			            case 3: 
			            	   historyService.deleteHistory(); 
			            	   break;
			            	   
			            case 4: 
			            	   historyService.viewAllHistory(); 
			            	   break;
			            	   
			            case 5: 
			            	   System.out.println("Back to Admin Menu");
			            	   break;
			            	   
			            default: 
			            	    System.out.println("Invalid Option!");
			        }

			    } while(hChoice != 5);
			    break;

			default:
				System.out.println("Wrong Choice");
			}

		} while (true);
	}
}
