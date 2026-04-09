package org.techhub.service;

import java.util.Scanner;
import org.techhub.model.CityModel;
import org.techhub.repository.CityRepository;
import org.techhub.repository.CityRepositoryImpl;

public class CityServiceImpl implements CityService 
{
    Scanner sc;
    CityRepository repo;

    public CityServiceImpl(Scanner sc) 
    {
        this.sc = sc;
        repo = new CityRepositoryImpl();
    }

    @Override
    public void addCity() 
    {
        CityModel c = new CityModel();

        System.out.print("Enter City ID: ");
        c.setCityId(sc.nextInt());

        System.out.print("Enter City Name: ");
        sc.nextLine();
        c.setCityName(sc.nextLine());

        if (repo.addCity(c))
            System.out.println("City Added Successfully!");
        else
            System.out.println("Failed to Add City!");
    }

    @Override
    public void updateCity() 
    {
        CityModel c = new CityModel();

        System.out.print("Enter City ID to Update: ");
        c.setCityId(sc.nextInt());

        System.out.print("Enter New City Name: ");
        sc.nextLine();
        c.setCityName(sc.nextLine());

        if (repo.updateCity(c))
            System.out.println("City Updated Successfully!");
        else
            System.out.println("Failed to Update City!");
    }

    @Override
    public void deleteCity() 
    {
        System.out.print("Enter City ID to Delete: ");
        int id = sc.nextInt();

        if (repo.deleteCity(id))
            System.out.println("City Deleted Successfully!");
        else
            System.out.println("Failed to Delete City!");
    }

    @Override
    public void viewCity() 
    {
        repo.viewCity();
    }

    @Override
    public void getAllCity() 
    {
        repo.getAllCity().forEach(c -> 
            System.out.println(c.getCityId() + "  " + c.getCityName())
        );
    }
}
