package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Training 
{
    private int dataset_id;
    private int area_sqft;
    private int rooms;
    private double price;
    private double location_score;
    private double amenity_score;
    private String recommended_property;
}
