package org.techhub.service;

import org.techhub.model.UserModel;
import org.techhub.repository.UserRepository;
import org.techhub.repository.UserRepositoryImpl;

public class UserServiceImpl implements UserService
{
    
	UserRepository  userRepository =new UserRepositoryImpl();
	
	public boolean isAddNewUser(UserModel model) {
		
		return userRepository.isAddNewUser(model);
	}

}
