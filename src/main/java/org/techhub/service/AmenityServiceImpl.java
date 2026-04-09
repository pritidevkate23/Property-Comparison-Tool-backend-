package org.techhub.service;

import java.util.List;
import java.util.Scanner;

import org.techhub.model.AmenityMaster;
import org.techhub.repository.AmenityRepository;
import org.techhub.repository.AmenityRepositoryImpl;

public class AmenityServiceImpl implements AmenityService
{
    Scanner xyz;
    AmenityRepository repo;

    public AmenityServiceImpl(Scanner xyz) 
    {
        this.xyz = xyz;
        repo = new AmenityRepositoryImpl();
    }

    @Override
    public void addAmenity() 
    {
        System.out.print("Enter Amenity Name: ");
        String name = xyz.nextLine();

        AmenityMaster a = new AmenityMaster(0, name);

        if (repo.addAmenity(a))
        {
            System.out.println("Amenity Added Successfully!");
        }
        else 
        {
            System.out.println("Failed to Add Amenity!");
        }
    }

    @Override
    public void updateAmenity() 
    {
        System.out.print("Enter Amenity ID to Update: ");
        int id = xyz.nextInt(); 
        xyz.nextLine();

        System.out.print("Enter New Amenity Name: ");
        String name = xyz.nextLine();

        AmenityMaster a = new AmenityMaster(id, name);

        if (repo.updateAmenity(a))
        {
            System.out.println("Amenity Updated Successfully!");
        }
        else
        {
            System.out.println("Failed to Update Amenity!");
        }
    }

    @Override
    public void deleteAmenity() 
    {
        System.out.print("Enter Amenity ID to Delete: ");
        int id = xyz.nextInt(); 
        xyz.nextLine();

        if (repo.deleteAmenity(id))
        {
            System.out.println("Amenity Deleted Successfully!");
        }
        else
        {
            System.out.println("Failed to Delete Amenity!");
        }
    }

    @Override
    public void viewAllAmenities()
    {
        List<AmenityMaster> list = repo.getAllAmenities();

        for (AmenityMaster a : list) 
        {
            System.out.println(a.getAmenityId() + " \t " + a.getAmenityName());
        }
    }
}
