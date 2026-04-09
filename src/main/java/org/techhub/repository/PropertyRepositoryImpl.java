package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.Property;

public class PropertyRepositoryImpl extends DBInitialize implements PropertyRepository 
{
	@Override
	public boolean addProperty(Property p) 
	{
		try
		{
			PreparedStatement ps = conn.prepareStatement("INSERT INTO property(property_name,address,area_sqft,rooms,price,location_id,category_id) VALUES(?,?,?,?,?,?,?)");

			ps.setString(1, p.getProperty_name());
			ps.setString(2, p.getAddress());
			ps.setInt(3, p.getArea_sqft());
			ps.setInt(4, p.getRooms());
			ps.setDouble(5, p.getPrice());
			ps.setInt(6, p.getLocation_id());
			ps.setInt(7, p.getCategory_id());

			return ps.executeUpdate() > 0;
		}
		catch(Exception ex) 
		{ 
			System.out.println("Error is:"+ex);
		}
		return false;
	}

	@Override
	public boolean updateProperty(Property p) 
	{
		try 
		{
			PreparedStatement ps = conn.prepareStatement("UPDATE property SET property_name=?, address=?, area_sqft=?, rooms=?, price=?, location_id=?, category_id=? WHERE property_id=?");

			ps.setString(1, p.getProperty_name());
			ps.setString(2, p.getAddress());
			ps.setInt(3, p.getArea_sqft());
			ps.setInt(4, p.getRooms());
			ps.setDouble(5, p.getPrice());
			ps.setInt(6, p.getLocation_id());
			ps.setInt(7, p.getCategory_id());
			ps.setInt(8, p.getProperty_id());

			return ps.executeUpdate() > 0;
		}
		catch(Exception ex) 
		{ 
			System.out.println("Error is:"+ex);
		}
		return false;
	}

	@Override
	public boolean deleteProperty(int id)
	{
		try 
		{
			PreparedStatement ps = conn.prepareStatement("DELETE FROM property WHERE property_id=?");
			ps.setInt(1, id);

			return ps.executeUpdate() > 0;
		}
		catch(Exception ex) 
		{ 
			System.out.println("Error is:"+ex);
		}
		return false;
	}

	@Override
	public List<Property> viewAllProperties() 
	{

		List<Property> list = new ArrayList<>();

		try 
		{
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM property");
			ResultSet rs = ps.executeQuery();

			while (rs.next())
			{
				Property p = new Property();
				p.setProperty_id(rs.getInt("property_id"));
				p.setProperty_name(rs.getString("property_name"));
				p.setAddress(rs.getString("address"));
				p.setArea_sqft(rs.getInt("area_sqft"));
				p.setRooms(rs.getInt("rooms"));
				p.setPrice(rs.getDouble("price"));
				p.setLocation_id(rs.getInt("location_id"));
				p.setCategory_id(rs.getInt("category_id"));

				list.add(p);
			}
		}
		catch(Exception ex) 
		{ 
			System.out.println("Error is:"+ex);
		}

		return list;
	}
}
