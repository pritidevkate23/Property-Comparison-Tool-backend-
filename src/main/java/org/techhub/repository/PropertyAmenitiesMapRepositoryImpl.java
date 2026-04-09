package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.PropertyAmenitiesMap;

public class PropertyAmenitiesMapRepositoryImpl extends DBInitialize implements PropertyAmenitiesMapRepository 
{

    @Override
    public boolean addMapping(PropertyAmenitiesMap map) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO property_amenities_map(property_id, amenity_id) VALUES(?, ?)");
            stmt.setInt(1, map.getProperty_id());
            stmt.setInt(2, map.getAmenity_id());
            
            return stmt.executeUpdate() > 0;
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public boolean updateMapping(PropertyAmenitiesMap map) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE property_amenities_map SET property_id=?, amenity_id=? WHERE map_id=?");
            stmt.setInt(1, map.getProperty_id());
            stmt.setInt(2, map.getAmenity_id());
            stmt.setInt(3, map.getMap_id());
            
            return stmt.executeUpdate() > 0;
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public boolean deleteMapping(int mapId) {
        try {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM property_amenities_map WHERE map_id=?");
            stmt.setInt(1, mapId);
            return stmt.executeUpdate() > 0;
            
        }
        catch(Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return false;
    }

    @Override
    public List<PropertyAmenitiesMap> getAllMappings() {
        List<PropertyAmenitiesMap> list = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM property_amenities_map");
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) 
            {
                PropertyAmenitiesMap map = new PropertyAmenitiesMap();
                map.setMap_id(rs.getInt("map_id"));
                map.setProperty_id(rs.getInt("property_id"));
                map.setAmenity_id(rs.getInt("amenity_id"));
                list.add(map);
            }
        } 
        catch(Exception ex) 
        {
            System.out.println("Error is: " + ex);
        }
        return list;
    }
}
