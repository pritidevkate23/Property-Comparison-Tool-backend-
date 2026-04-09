package org.techhub.repository;

import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.UserModel;

public class UserRepositoryImpl extends DBInitialize implements UserRepository{

	@Override
	public boolean isAddNewUser(UserModel model) {
		try 
		{
			stmt=conn.prepareStatement("insert into ttuser values('0',?,?,?,?,?,?)");
			stmt.setString(1, model.getName());
			stmt.setString(2, model.getEmail());
			stmt.setString(3, model.getContact());
			stmt.setString(4, model.getRole());
			stmt.setString(5, model.getPassword());
			stmt.setBoolean(6, model.isStatus());
			
			return stmt.executeUpdate()>0?true:false;			
			
		}
		catch(Exception ex)
		{
			System.out.println("Error is: "+ex);
			return false;
		}
	}

}
