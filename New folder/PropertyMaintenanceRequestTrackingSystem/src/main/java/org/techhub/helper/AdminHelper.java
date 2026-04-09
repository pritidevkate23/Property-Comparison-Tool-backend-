package org.techhub.helper;

import java.util.*;

import org.techhub.model.PropertyModel;
import org.techhub.model.UserModel;


public class AdminHelper {
	public static void startWorking() {
		do {
			Scanner xyz = new Scanner(System.in);
			System.out.println("Enter your choice");
			System.out.println("1:Add New Property.");
			System.out.println("2.View All Properties.");
			System.out.println("3.Delete Property using its id.");
			System.out.println("4.Update Property");
            System.out.println("5. Add New User i.e tenant or technician.");
            
			int choice = xyz.nextInt();
			xyz.nextLine();
			
			switch (choice) {
			case 1:
				
				System.out.println("Enter property name and property address");
				String propName = xyz.nextLine();
				String propAddress = xyz.nextLine();
				PropertyModel propModel = new PropertyModel();
				propModel.setName(propName);
				propModel.setAddress(propAddress);
				boolean result = ServicesHelper.proService.isSaveProperty(propModel);
				if (result) {
					System.out.println("Property added Successfully....");
				} else {
					System.out.println("Property not added.....");
				}
				break;

			case 2:
				List<PropertyModel> list = ServicesHelper.proService.getAllProperties();
				list.forEach((model) -> System.out.println(
						model.getPid() + "\t" + model.getName() + "\t" + model.getAddress() + "\t" + model.isStatus()));
				break;
			case 3:
				  System.out.println("Enter Property id for delete property.");
				  int propId=xyz.nextInt();
				  boolean b=ServicesHelper .proService.isDeleteProperty(propId);
				  if(b)
				  {
					  System.out.println("Property Deleted Successfully....");
				  }
				  else {
					  System.out.println("Property node Present using id: "+propId);
				  }
				break;
				
			case 4:
				  System.out.println("Enter Property name and address as well as id");
				  String name=xyz.nextLine();
				  String address=xyz.nextLine();
				  propId=xyz.nextInt();
				  PropertyModel model=new PropertyModel();
				  model.setName(name);
				  model.setPid(propId);
				  PropertyModel m=ServicesHelper .proService.updateProperty(model);		  
				  if(m!=null)
				  {
					  System.out.println("Update property data.");
					  System.out.println(m.getPid()+"\t"+m.getName()+"\t"+m.getAddress());
				  }
				  else {
					  System.out.println("Property not Update.");
				  }
				  break;
				  
			case 5:
				   System.out.println("Enter name email contact role password and status.");
				   name=xyz.nextLine();
				   String email=xyz.nextLine();
				   String contact=xyz.nextLine();
				   String role=xyz.nextLine();
				   String password=xyz.nextLine();
				   UserModel umodel= new UserModel();
				   umodel.setName(name);
				   umodel.setEmail(email);
				   umodel.setContact(contact);
				   umodel.setPassword(password);
				   umodel.setRole(role);
				   
				   b=ServicesHelper.userService.isAddNewUser(umodel);
				   if(b)
				   {
					  System.out.println("User Added Successfully...");
				   }
				   else {
					   System.out.println("Some Problems is there...");
				   }
				   break;
			case 8:
				break;

			default:
				System.out.println("Wrong Choice");
			}

		} while (true);
	}
}
