package org.techhub.exception;

public class PropertyNodeFoundException extends RuntimeException 
{
   int id;
   public PropertyNodeFoundException(int x)
   {
	   id=x;
   }
   public String getErrorMsg()
   {
	   return "Property not Found Using this "+id;
   }
}
