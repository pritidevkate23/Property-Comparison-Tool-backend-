package org.techhub.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Property 
{
    private int property_id;
    private String property_name;
    private String address;
    private int area_sqft;
    private int rooms;
    private double price;
    private int location_id;
    private int category_id;
}
