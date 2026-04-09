package org.techhub.repository;

import java.util.List;
import org.techhub.model.Property;

public interface PropertyRepository {

    boolean addProperty(Property p);
    boolean updateProperty(Property p);
    boolean deleteProperty(int id);
    List<Property> viewAllProperties();
}
