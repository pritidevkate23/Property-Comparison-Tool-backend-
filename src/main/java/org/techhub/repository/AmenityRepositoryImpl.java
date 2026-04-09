package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.AmenityMaster;

public class AmenityRepositoryImpl extends DBInitialize implements AmenityRepository
{
    @Override
    public boolean addAmenity(AmenityMaster a) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO amenity_master(amenity_name) VALUES(?)");
            stmt.setString(1, a.getAmenityName());
            return stmt.executeUpdate() > 0;
        }
        catch (Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean updateAmenity(AmenityMaster a) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE amenity_master SET amenity_name=? WHERE amenity_id=?");
            stmt.setString(1, a.getAmenityName());
            stmt.setInt(2, a.getAmenityId());
            return stmt.executeUpdate() > 0;
        }
        catch (Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean deleteAmenity(int id) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM amenity_master WHERE amenity_id=?");
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
        catch (Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public List<AmenityMaster> getAllAmenities() 
    {
        List<AmenityMaster> list = new ArrayList<>();
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM amenity_master");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                AmenityMaster a = new AmenityMaster();
                a.setAmenityId(rs.getInt("amenity_id"));
                a.setAmenityName(rs.getString("amenity_name"));
                list.add(a);
            }
        }
        catch (Exception ex) 
        { 
        	System.out.println("Error is:"+ex);
        }
        return list;
    }
}
