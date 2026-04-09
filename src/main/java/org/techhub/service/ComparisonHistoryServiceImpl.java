package org.techhub.service;

import java.util.List;
import java.util.Scanner;
import java.sql.Timestamp;
import org.techhub.model.ComparisonHistory;
import org.techhub.repository.ComparisonHistoryRepository;
import org.techhub.repository.ComparisonHistoryRepositoryImpl;

public class ComparisonHistoryServiceImpl implements ComparisonHistoryService 
{

    private Scanner xyz;
    private ComparisonHistoryRepository repo;

    public ComparisonHistoryServiceImpl(Scanner xyz)
    {
        this.xyz = xyz;
        this.repo = new ComparisonHistoryRepositoryImpl();
    }

    @Override
    public void addHistory() 
    {
        ComparisonHistory ch = new ComparisonHistory();

        System.out.print("Enter History ID: ");
        ch.setHistory_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter Compared Property IDs (e.g., 3,7,10): ");
        ch.setCompared_pids(xyz.nextLine());

        System.out.print("Enter Best Property ID: ");
        ch.setBest_pid(xyz.nextInt());
        xyz.nextLine();

        ch.setDate_time(new Timestamp(System.currentTimeMillis()));

        if(repo.addHistory(ch))
        {
            System.out.println("History Added Successfully!");
        }
        else
        {
            System.out.println("Failed to Add History!");
        }
    }

    @Override
    public void updateHistory()
    {
        ComparisonHistory ch = new ComparisonHistory();

        System.out.print("Enter History ID to Update: ");
        ch.setHistory_id(xyz.nextInt());
        xyz.nextLine();

        System.out.print("Enter Compared Property IDs (e.g., 3,7,10): ");
        ch.setCompared_pids(xyz.nextLine());

        System.out.print("Enter Best Property ID: ");
        ch.setBest_pid(xyz.nextInt());
        xyz.nextLine();

        ch.setDate_time(new Timestamp(System.currentTimeMillis()));

        if(repo.updateHistory(ch)) 
        {
            System.out.println("History Updated Successfully!");
        }
        else 
        {
            System.out.println("Failed to Update History!");
        }
    }

    @Override
    public void deleteHistory() 
    {
        System.out.print("Enter History ID to Delete: ");
        int id = xyz.nextInt();
        xyz.nextLine();

        if(repo.deleteHistory(id)) 
        {
            System.out.println("History Deleted Successfully!");
        }
        else 
        {
            System.out.println("Failed to Delete History!");
        }
    }

    @Override
    public void viewAllHistory() 
    {
        List<ComparisonHistory> list = repo.getAllHistory();
        for(ComparisonHistory ch : list) 
        {
            System.out.println(ch.getHistory_id() + " \t" + ch.getCompared_pids() + " \t " + ch.getBest_pid() + " \t " + ch.getDate_time());
        }
    }
}
