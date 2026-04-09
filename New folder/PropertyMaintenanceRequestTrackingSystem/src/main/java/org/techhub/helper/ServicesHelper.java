package org.techhub.helper;

import org.techhub.service.PropertyService;
import org.techhub.service.PropertyServiceImpl;
import org.techhub.service.UserService;
import org.techhub.service.UserServiceImpl;


public class ServicesHelper 
{
    static PropertyService proService=new PropertyServiceImpl();
    static UserService userService=new UserServiceImpl();
}
