package org.techhub.model;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PropertyModel 
{
   private int property_id;
   private String  property_name;
   private String address;
   private int area_sqft;
   private int room;
   private double price;
   
}
