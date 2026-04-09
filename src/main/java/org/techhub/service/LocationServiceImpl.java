package org.techhub.service;

import java.util.Scanner;
import org.techhub.model.LocationModel;
import org.techhub.repository.LocationRepository;
import org.techhub.repository.LocationRepositoryImpl;

public class LocationServiceImpl implements LocationService 
{
    Scanner xyz;
    LocationRepository repo;

    public LocationServiceImpl(Scanner xyz) 
    {
        this.xyz = xyz;
        repo = new LocationRepositoryImpl();
    }

    @Override
    public void addLocation() 
    {
        LocationModel loc = new LocationModel();

        System.out.print("Enter Location Name: ");
        loc.setLocation_name(xyz.nextLine());

        System.out.print("Enter City ID: ");
        loc.setCity_id(xyz.nextInt());
        xyz.nextLine();

        if (repo.addLocation(loc))
        {
            System.out.println("Location Added Successfully!");
        }
        else {
            System.out.println("Failed to Add Location!");
        }
    }

    @Override
    public void updateLocation() 
    {
        LocationModel loc = new LocationModel();

        System.out.print("Enter Location ID: ");
        loc.setLocation_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter New Location Name: ");
        loc.setLocation_name(xyz.nextLine());

        System.out.print("Enter New City ID: ");
        loc.setCity_id(xyz.nextInt());
        xyz.nextLine();

        if (repo.updateLocation(loc))
        {
            System.out.println("Location Updated Successfully!");
        }
        else
        {
            System.out.println("Failed to Update!");
        }
    }

    @Override
    public void deleteLocation() 
    {
        System.out.print("Enter Location ID: ");
        int id = xyz.nextInt();
        xyz.nextLine();

        if (repo.deleteLocation(id))
        {
            System.out.println("Location Deleted Successfully!");
        }
        else
        {
            System.out.println("Failed to Delete!");
        }
    }

    @Override
    public void viewAllLocations() 
    {
        repo.viewLocations();
    }
}
