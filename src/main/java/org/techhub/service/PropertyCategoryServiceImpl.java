package org.techhub.service;

import java.util.*;
import org.techhub.model.PropertyCategoryModel;
import org.techhub.repository.PropertyCategoryRepository;
import org.techhub.repository.PropertyCategoryRepositoryImpl;

public class PropertyCategoryServiceImpl implements PropertyCategoryService 
{

    Scanner xyz;
    
    PropertyCategoryRepository repo = new PropertyCategoryRepositoryImpl();

    public PropertyCategoryServiceImpl(Scanner xyz) {
        this.xyz = xyz;
    }

    @Override
    public void addCategory() 
    {
        System.out.println("Enter Category Name:");
        String name = xyz.nextLine();

        PropertyCategoryModel model = new PropertyCategoryModel();
        model.setCategory_name(name);

        if (repo.addCategory(model))
        {
            System.out.println("Category Added Successfully!");
        }
        else
        {
            System.out.println("Failed to Add Category!");
        }
    }

    @Override
    public void updateCategory() 
    {
        System.out.println("Enter Category ID:");
        int id = xyz.nextInt();
        xyz.nextLine();

        System.out.println("Enter New Category Name:");
        String name = xyz.nextLine();

        PropertyCategoryModel model = new PropertyCategoryModel();
        model.setCategory_id(id);
        model.setCategory_name(name);

        if (repo.updateCategory(model))
        {
            System.out.println("Category Updated Successfully!");
        }
        else
        {
            System.out.println("Failed to Update Category!");
        }
    }

    @Override
    public void deleteCategory()
    {
        System.out.println("Enter Category ID to Delete:");
        int id = xyz.nextInt();
        xyz.nextLine();

        if (repo.deleteCategory(id))
        {
            System.out.println("Category Deleted Successfully!");
        }
        else
        {
            System.out.println("Failed to Delete Category!");
        }
    }

    @Override
    public void viewCategories()
    {
        
        
        repo.viewCategories().forEach(c ->
            System.out.println("ID: " + c.getCategory_id() +  " \t Name: " + c.getCategory_name()));
    }
}
