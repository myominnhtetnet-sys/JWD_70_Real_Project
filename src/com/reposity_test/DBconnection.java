package com.reposity_test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
	
	public static Connection con=null;
	
	public static Connection getConnection() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jwd70","root","root");
		}catch(ClassNotFoundException e) {
			System.out.println("Driver error "+ e.getMessage());
		} catch (SQLException e) {
			System.out.println("Connection error "+e.getMessage());
		}
		return con;
	}
}
