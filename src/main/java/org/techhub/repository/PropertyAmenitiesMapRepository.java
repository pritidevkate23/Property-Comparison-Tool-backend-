package org.techhub.repository;

import java.util.List;
import org.techhub.model.PropertyAmenitiesMap;

public interface PropertyAmenitiesMapRepository 
{
    boolean addMapping(PropertyAmenitiesMap map);
    boolean updateMapping(PropertyAmenitiesMap map);
    boolean deleteMapping(int mapId);
    List<PropertyAmenitiesMap> getAllMappings();
}
