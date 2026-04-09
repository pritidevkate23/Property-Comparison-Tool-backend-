package org.techhub.service;

import org.techhub.model.AdminLogin;
import org.techhub.repository.*;
public class ValidateAdminImpl implements  ValidateAdmin{

	ValidateAdminRepo validateRepo=new ValidateAdminRepoImpl();
	@Override
	public boolean verifyAdminLogin(AdminLogin login) 
	{
		// TODO Auto-generated method stub
		return validateRepo.ValidateAdminLogin(login);
	}

}
