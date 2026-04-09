package org.techhub.service;

import java.util.List;
import java.util.Scanner;

import org.techhub.model.Training;
import org.techhub.repository.TrainingRepository;
import org.techhub.repository.TrainingRepositoryImpl;

public class TrainingServiceImpl implements TrainingService 
{
    private Scanner xyz;
    private TrainingRepository repo;

    public TrainingServiceImpl(Scanner xyz)
    {
        this.xyz = xyz;
        this.repo = new TrainingRepositoryImpl();
    }

    @Override
    public void addDataset() 
    {
        Training t = new Training();

        System.out.print("Enter Dataset ID: ");
        t.setDataset_id(xyz.nextInt());

        System.out.print("Enter Area Sqft: ");
        t.setArea_sqft(xyz.nextInt());

        System.out.print("Enter Rooms: ");
        t.setRooms(xyz.nextInt());

        System.out.print("Enter Price: ");
        t.setPrice(xyz.nextDouble());

        System.out.print("Enter Location Score: ");
        t.setLocation_score(xyz.nextDouble());

        System.out.print("Enter Amenity Score: ");
        t.setAmenity_score(xyz.nextDouble());
        xyz.nextLine();

        System.out.print("Enter Recommended Property: ");
        t.setRecommended_property(xyz.nextLine());

        if(repo.addDataset(t))
        {
            System.out.println("Dataset Added Successfully!");
        }
        else
        {
            System.out.println("Failed to Add Dataset.");
        }
    }

    @Override
    public void updateDataset() 
    {
        Training t = new Training();

        System.out.print("Enter Dataset ID to Update: ");
        t.setDataset_id(xyz.nextInt());

        System.out.print("Enter Area Sqft: ");
        t.setArea_sqft(xyz.nextInt());

        System.out.print("Enter Rooms: ");
        t.setRooms(xyz.nextInt());

        System.out.print("Enter Price: ");
        t.setPrice(xyz.nextDouble());

        System.out.print("Enter Location Score: ");
        t.setLocation_score(xyz.nextDouble());

        System.out.print("Enter Amenity Score: ");
        t.setAmenity_score(xyz.nextDouble());
        xyz.nextLine();

        System.out.print("Enter Recommended Property: ");
        t.setRecommended_property(xyz.nextLine());

        if(repo.updateDataset(t))
        {
            System.out.println("Dataset Updated Successfully!");
        }
        else
        {
            System.out.println("Failed to Update Dataset.");
        }
    }

    @Override
    public void deleteDataset() 
    {
        System.out.print("Enter Dataset ID to Delete: ");
        int id = xyz.nextInt();

        if(repo.deleteDataset(id))
        {
            System.out.println("Dataset Deleted Successfully!");
        }
        else {
            System.out.println("Failed to Delete Dataset.");
        }
    }

    @Override
    public void viewAllDataset() 
    {
        List<Training> list = repo.getAllDataset();

        for(Training t : list)
        {
            System.out.println(t.getDataset_id() + " \t " + t.getArea_sqft() + " \t " + t.getRooms() + " \t " + t.getPrice() + " \t " + t.getLocation_score() + " \t " + t.getAmenity_score() + " \t " + t.getRecommended_property());
        }
    }
}
