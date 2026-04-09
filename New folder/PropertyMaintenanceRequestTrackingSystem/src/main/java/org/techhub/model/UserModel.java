package org.techhub.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserModel 
{
    private int userid;
    private String name;
    private String email;
    private String contact;
    private String role;
    private String password;
    private boolean status;
	
}
