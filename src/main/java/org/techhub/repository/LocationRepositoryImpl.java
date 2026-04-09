package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.LocationModel;

public class LocationRepositoryImpl extends DBInitialize implements LocationRepository 
{
    @Override
    public boolean addLocation(LocationModel loc) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO location(location_name, city_id) VALUES(?, ?)");
            stmt.setString(1, loc.getLocation_name());
            stmt.setInt(2, loc.getCity_id());

            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public boolean updateLocation(LocationModel loc) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE location SET location_name=?, city_id=? WHERE location_id=?");
            stmt.setString(1, loc.getLocation_name());
            stmt.setInt(2, loc.getCity_id());
            stmt.setInt(3, loc.getLocation_id());

            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public boolean deleteLocation(int locationId) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM location WHERE location_id=?");
            stmt.setInt(1, locationId);

            return stmt.executeUpdate() > 0;
        } 
        catch (Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public List<LocationModel> getAllLocations() 
    {
        List<LocationModel> list = new ArrayList<>();
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM location");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                LocationModel loc = new LocationModel();
                loc.setLocation_id(rs.getInt("location_id"));
                loc.setLocation_name(rs.getString("location_name"));
                loc.setCity_id(rs.getInt("city_id"));
                list.add(loc);
            }
        } 
        catch (Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return list;
    }

    @Override
    public void viewLocations() 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM location");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                System.out.println(rs.getInt("location_id") + "  " + rs.getString("location_name") + "  CityID: " + rs.getInt("city_id"));
            }
        } 
        catch (Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
    }
}
