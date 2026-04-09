package org.techhub.service;

import org.techhub.model.PropertyModel;
import java.util.*;

public interface PropertyService 
{
    public boolean isSaveProperty(PropertyModel model);
    public List<PropertyModel> getAllProperties();
    public PropertyModel updateProperty(PropertyModel model);
    public boolean isDeleteProperty(int propId);	
    
}
