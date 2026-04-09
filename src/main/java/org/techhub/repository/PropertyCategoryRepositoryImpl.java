package org.techhub.repository;

import java.sql.*;
import java.util.*;
import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.PropertyCategoryModel;

public class PropertyCategoryRepositoryImpl extends DBInitialize implements PropertyCategoryRepository
{
    @Override
    public boolean addCategory(PropertyCategoryModel model) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO property_category(category_name) VALUES (?)");

            stmt.setString(1, model.getCategory_name());
            
            return stmt.executeUpdate() > 0;
        }
        catch (Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean updateCategory(PropertyCategoryModel model) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("UPDATE property_category SET category_name=? WHERE category_id=?");

            stmt.setString(1, model.getCategory_name());
            stmt.setInt(2, model.getCategory_id());
            
            return stmt.executeUpdate() > 0;
        }
        catch (Exception ex)
        {
        	System.out.println("Error is:"+ex);
        }
        return false;
    }

    @Override
    public boolean deleteCategory(int id) 
    {
        try 
        {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM property_category WHERE category_id=?");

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
    public List<PropertyCategoryModel> viewCategories() 
    {
        List<PropertyCategoryModel> list = new ArrayList<>();

        try 
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM property_category");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) 
            {
                PropertyCategoryModel m = new PropertyCategoryModel();
                m.setCategory_id(rs.getInt("category_id"));
                m.setCategory_name(rs.getString("category_name"));
                list.add(m);
            }
        }
        catch (Exception ex) 
        {
        	System.out.println("Error is:"+ex);
        }
        return list;
    }
}
