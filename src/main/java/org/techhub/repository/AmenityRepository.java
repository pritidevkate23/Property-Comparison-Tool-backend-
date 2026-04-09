package org.techhub.repository;

import java.util.List;
import org.techhub.model.AmenityMaster;

public interface AmenityRepository 
{
    boolean addAmenity(AmenityMaster a);
    boolean updateAmenity(AmenityMaster a);
    boolean deleteAmenity(int id);
    List<AmenityMaster> getAllAmenities();
}
