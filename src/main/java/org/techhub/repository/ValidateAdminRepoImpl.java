package org.techhub.repository;

import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.AdminLogin;

public class ValidateAdminRepoImpl extends DBInitialize implements ValidateAdminRepo
{

	@Override
	public boolean ValidateAdminLogin(AdminLogin login) 
	{
		try
		{
			stmt=conn.prepareStatement("Select * from adminlogin where username=? and password=?");
			stmt.setString(1,login.getUsername());
			stmt.setString(2,login.getPassword());
			rs=stmt.executeQuery();
			if(rs.next())
			{
				return true;
			}
			else 
			{
				return false;
			}
		}
		catch(Exception ex)
		{
			System.out.println("Error is "+ex);
			return false;
		}
	}

}
