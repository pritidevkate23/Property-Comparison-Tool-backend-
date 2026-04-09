package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.Training;

public class TrainingRepositoryImpl extends DBInitialize implements TrainingRepository
{
    @Override
    public boolean addDataset(Training t) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO ml_training_dataset(dataset_id, area_sqft, rooms, price, location_score, amenity_score, recommended_property) VALUES(?,?,?,?,?,?,?)");

            stmt.setInt(1, t.getDataset_id());
            stmt.setInt(2, t.getArea_sqft());
            stmt.setInt(3, t.getRooms());
            stmt.setDouble(4, t.getPrice());
            stmt.setDouble(5, t.getLocation_score());
            stmt.setDouble(6, t.getAmenity_score());
            stmt.setString(7, t.getRecommended_property());

            return stmt.executeUpdate() > 0;
        }
        catch(Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean updateDataset(Training t) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE ml_training_dataset SET area_sqft=?, rooms=?, price=?, location_score=?, amenity_score=?, recommended_property=? WHERE dataset_id=?");

            stmt.setInt(1, t.getArea_sqft());
            stmt.setInt(2, t.getRooms());
            stmt.setDouble(3, t.getPrice());
            stmt.setDouble(4, t.getLocation_score());
            stmt.setDouble(5, t.getAmenity_score());
            stmt.setString(6, t.getRecommended_property());
            stmt.setInt(7, t.getDataset_id());

            return stmt.executeUpdate() > 0;
        }
        catch(Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean deleteDataset(int id) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM ml_training_dataset WHERE dataset_id=?");
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
        catch(Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public List<Training> getAllDataset() 
    {
        List<Training> list = new ArrayList<>();

        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM ml_training_dataset");
            ResultSet rs = stmt.executeQuery();

            while(rs.next())
            {
                Training t = new Training();
                t.setDataset_id(rs.getInt("dataset_id"));
                t.setArea_sqft(rs.getInt("area_sqft"));
                t.setRooms(rs.getInt("rooms"));
                t.setPrice(rs.getDouble("price"));
                t.setLocation_score(rs.getDouble("location_score"));
                t.setAmenity_score(rs.getDouble("amenity_score"));
                t.setRecommended_property(rs.getString("recommended_property"));

                list.add(t);
            }
        }
        catch(Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }

        return list;
    }
}
