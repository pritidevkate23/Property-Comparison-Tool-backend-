package org.techhub.repository;

import java.util.List;
import org.techhub.model.PropertyCategoryModel;

public interface PropertyCategoryRepository 
{
    boolean addCategory(PropertyCategoryModel model);
    boolean updateCategory(PropertyCategoryModel model);
    boolean deleteCategory(int id);
    List<PropertyCategoryModel> viewCategories();
}
