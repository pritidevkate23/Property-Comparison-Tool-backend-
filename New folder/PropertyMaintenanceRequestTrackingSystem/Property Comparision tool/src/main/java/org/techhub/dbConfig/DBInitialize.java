package org.techhub.dbConfig;

import java.io.*;
import java.io.File;
import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;
public class DBInitialize 
{
	 protected Connection conn;
	    protected PreparedStatement stmt;
	    protected ResultSet rs;
	    private FileInputStream fin;
	    public DBInitialize()
	    {	   
	        try
	        {
	            File f = new File("");
	            String rootPath = f.getAbsolutePath() + "/src/main/resources/db.properties";

	            FileInputStream fin = new FileInputStream(rootPath);

	            Properties p = new Properties();
	            p.load(fin);

	            String username = p.getProperty("username");
	            String password = p.getProperty("password");
	            String url = p.getProperty("url");
	            String driverClass = p.getProperty("driver");

	            System.out.println(username);

	            Class.forName(driverClass);

	            conn = DriverManager.getConnection(url, username, password);		 

	            if(conn != null)
	            {
	                System.out.println("Database is Connected...");
	            }
	            else {
	                System.out.println("Database is not connected...");
	            }
	        }
	        catch(Exception ex)
	        {
	            System.out.println("Error is: " + ex);
	        }
	    }
	    
	   /* private void createStmt()
	    {
	    	
	    }
	    public static void main(String[] args)
	    {
	        new DBInitialize();
	    }*/
	}
