package org.techhub.service;

import java.util.List;
import java.util.Scanner;
import org.techhub.model.PropertyAmenitiesMap;
import org.techhub.repository.PropertyAmenitiesMapRepository;
import org.techhub.repository.PropertyAmenitiesMapRepositoryImpl;

public class PropertyAmenitiesServiceImpl implements PropertyAmenitiesService 
{

    private Scanner xyz;
    private PropertyAmenitiesMapRepository repo;

    public PropertyAmenitiesServiceImpl(Scanner sc) 
    {
        this.xyz = sc;
        this.repo = new PropertyAmenitiesMapRepositoryImpl();
    }

    @Override
    public void addMapping() 
    {
        PropertyAmenitiesMap map = new PropertyAmenitiesMap();

        System.out.print("Enter Property ID: ");
        map.setProperty_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter Amenity ID: ");
        map.setAmenity_id(xyz.nextInt());
        xyz.nextLine();

        if(repo.addMapping(map))
        {
            System.out.println("Mapping Added Successfully!");
        }
        else
        {
            System.out.println("Failed to Add Mapping.");
        }
    }

    @Override
    public void updateMapping() 
    {
        PropertyAmenitiesMap map = new PropertyAmenitiesMap();

        System.out.print("Enter Map ID to Update: ");
        map.setMap_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter New Property ID: ");
        map.setProperty_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter New Amenity ID: ");
        map.setAmenity_id(xyz.nextInt());
        xyz.nextLine();

        if(repo.updateMapping(map))
        {
            System.out.println("Mapping Updated Successfully!");
        }
        else
        {
            System.out.println("Failed to Update Mapping.");
        }
    }

    @Override
    public void deleteMapping() 
    {
        System.out.print("Enter Map ID to Delete: ");
        int id = xyz.nextInt();
        xyz.nextLine();

        if(repo.deleteMapping(id))
        {
            System.out.println("Mapping Deleted Successfully!");
        }
        else
        {
            System.out.println("Failed to Delete Mapping.");
        }
    }

    @Override
    public void viewAllMappings() 
    {
        List<PropertyAmenitiesMap> list = repo.getAllMappings();
        
        for(PropertyAmenitiesMap m : list) 
        {
            System.out.println(m.getMap_id() + " \t " + m.getProperty_id() + " \t " + m.getAmenity_id());
        }
    }
}
