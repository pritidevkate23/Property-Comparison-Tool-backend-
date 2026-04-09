package org.techhub.clientApp;

import java.util.*;
import org.techhub.helper.AdminHelper;
import org.techhub.model.AdminLogin;
import org.techhub.service.ValidateAdmin;
import org.techhub.service.ValidateAdminImpl;

public class ClientApplication 
{

	public static void main(String[] args) 
	{
		do 
		{
			Scanner xyz = new Scanner(System.in);
   
			System.out.println("1.Admin Login.");
			System.out.println("Enter Your Choice.");
			int choice = xyz.nextInt();
			switch (choice) 
			{
			case 1:
				xyz.nextLine();
				System.out.println("Enter username and password for admin");
				String username = xyz.nextLine();
				String password = xyz.nextLine();
				AdminLogin login = new AdminLogin();
				login.setPassword(password);
				login.setUsername(username);

				ValidateAdmin validateAdmin = new ValidateAdminImpl();
				boolean b = validateAdmin.verifyAdminLogin(login);
				if(b)
				{
					System.out.println("Admin Login Sucessfully.....");
					AdminHelper.startWorking();
				}
				else 
				{
					System.out.println("Invalid login");
				}
				break;

			case 4:
				System.exit(0);   
				break;

			default:
				System.out.println("Wrong Choice! Please Enter Valid Choice");
			}
		} while (true);
	}

}
