package org.techhub.service;

import org.techhub.model.Property;
import org.techhub.repository.PropertyRepository;
import org.techhub.repository.PropertyRepositoryImpl;

import java.util.List;
import java.util.Scanner;

public class PropertyServiceImpl implements PropertyService 
{

    private Scanner xyz;
    private PropertyRepository repo;

    public PropertyServiceImpl(Scanner sc) 
    {
        this.xyz= sc;
        this.repo = new PropertyRepositoryImpl();
    }

    @Override
    public void addProperty() 
    {
        Property p = new Property();

        System.out.print("Enter Property Name: ");
        p.setProperty_name(xyz.nextLine());

        System.out.print("Enter Address: ");
        p.setAddress(xyz.nextLine());

        System.out.print("Enter Area (sqft): ");
        p.setArea_sqft(xyz.nextInt());

        System.out.print("Enter Rooms: ");
        p.setRooms(xyz.nextInt());

        System.out.print("Enter Price: ");
        p.setPrice(xyz.nextDouble());

        System.out.print("Enter Location ID: ");
        p.setLocation_id(xyz.nextInt());

        System.out.print("Enter Category ID: ");
        p.setCategory_id(xyz.nextInt());
        xyz.nextLine();

        if (repo.addProperty(p))
        {
            System.out.println(" Property Added Successfully!");
        }
        else {
            System.out.println(" Failed to Add Property!");
        }
    }

    @Override
    public void updateProperty() {
        System.out.print("Enter Property ID to Update: ");
        int id = xyz.nextInt();
        xyz.nextLine();

        Property p = new Property();
        p.setProperty_id(id);

        System.out.print("Enter Property Name: ");
        p.setProperty_name(xyz.nextLine());

        System.out.print("Enter Address: ");
        p.setAddress(xyz.nextLine());

        System.out.print("Enter Area (sqft): ");
        p.setArea_sqft(xyz.nextInt());

        System.out.print("Enter Rooms: ");
        p.setRooms(xyz.nextInt());

        System.out.print("Enter Price: ");
        p.setPrice(xyz.nextDouble());

        System.out.print("Enter Location ID: ");
        p.setLocation_id(xyz.nextInt());

        System.out.print("Enter Category ID: ");
        p.setCategory_id(xyz.nextInt());
        xyz.nextLine();

        if (repo.updateProperty(p))
        {
            System.out.println(" Property Updated Successfully!");
        }
        else {
            System.out.println(" Failed to Update Property!");
        }
    }

    @Override
    public void deleteProperty() 
    {
        System.out.print("Enter Property ID to Delete: ");
        int id = xyz.nextInt();
        xyz.nextLine();

        if (repo.deleteProperty(id))
        {
            System.out.println(" Property Deleted Successfully!");
        }
        else
        {
            System.out.println(" Failed to Delete Property!");
        }
    }

    @Override
    public void viewAllProperties() 
    {
        List<Property> list = repo.viewAllProperties();

        System.out.println("\n--- All Properties ---");
       

        for (Property p : list)
        {
            System.out.println(p.getProperty_id() + "\t" +p.getProperty_name() + " \t " + p.getAddress() + " \t  " + p.getArea_sqft() + " \t  " + p.getRooms() + " \t " + p.getPrice() + " \t" + p.getLocation_id() + " \t " + p.getCategory_id());
        }
    }
}
