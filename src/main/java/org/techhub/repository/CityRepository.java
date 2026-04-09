package org.techhub.repository;

import java.util.List;
import org.techhub.model.CityModel;

public interface CityRepository 
{
    boolean addCity(CityModel city);
    boolean updateCity(CityModel city);
    boolean deleteCity(int cityId);
    List<CityModel> getAllCity();
    void viewCity();
}
