package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.CityModel;

public class CityRepositoryImpl extends DBInitialize implements CityRepository 
{
    @Override
    public boolean addCity(CityModel city) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO city(city_id, city_name) VALUES(?, ?)");
            stmt.setInt(1, city.getCityId());
            stmt.setString(2, city.getCityName());
            return stmt.executeUpdate() > 0;
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is:" + ex);
        }
        return false;
    }

    @Override
    public boolean updateCity(CityModel city) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE city SET city_name=? WHERE city_id=?");
            stmt.setString(1, city.getCityName());
            stmt.setInt(2, city.getCityId());
            return stmt.executeUpdate() > 0;
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is:" + ex);
        }
        return false;
    }

    @Override
    public boolean deleteCity(int cityId) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM city WHERE city_id=?");
            stmt.setInt(1, cityId);
            return stmt.executeUpdate() > 0;
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is:" + ex);
        }
        return false;
    }

    @Override
    public List<CityModel> getAllCity() 
    {
        List<CityModel> list = new ArrayList<>();
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM city");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                CityModel c = new CityModel();
                c.setCityId(rs.getInt("city_id"));
                c.setCityName(rs.getString("city_name"));
                list.add(c);
            }
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is:" + ex);
        }

        return list;
    }

    @Override
    public void viewCity() 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM city");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                System.out.println(rs.getInt("city_id") + "  " + rs.getString("city_name"));
            }
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is:" + ex);
        }
    }
}
