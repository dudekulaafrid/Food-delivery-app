package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {
	
	private static final String url = "jdbc:mysql://localhost:3306/dao_june";
	private static final String uname = "root";
	private static final String password = "Root";
	private static Connection con;
	public static Connection getConnection(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(url,uname,password);
			
			
			}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace(); 
		}
		return con;
		
		
		
	}


}
