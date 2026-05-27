package com.jdbc.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.Statement;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	String URL="jdbc:mysql://localhost:3306/";
    	String user="root";
    	String password="root";
    	String dbName="factory";
    	try {
    		// load and register
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		
    		// connect to database
    		Connection con = DriverManager.getConnection(URL,user,password);
    		
    		System.out.println("Succcessful");
    		// create the statement
    		Statement stmt = con.createStatement();
    		String query = "CREATE DATABASE "+dbName;
    		
    		//execute the query
    		stmt.executeUpdate(query);
    		System.out.println("Created");
    		
    		//close the connection 
    		con.close();
    		    		
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}

    	

    	
    }
}
