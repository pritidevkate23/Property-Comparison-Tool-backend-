package org.techhub.repository;

import java.util.List;
import org.techhub.model.LocationModel;

public interface LocationRepository 
{
    boolean addLocation(LocationModel loc);
    boolean updateLocation(LocationModel loc);
    boolean deleteLocation(int locationId);
    List<LocationModel> getAllLocations();
    void viewLocations();
}
