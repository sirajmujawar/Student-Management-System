package com.qsp.Student_Management_System.Connection_layer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {

	private final static String URL="jdbc:postgresql://localhost:5432/student_management_system";
	private final static String USER="postgres";
	private final static String PASSWORD="Siraj@123";
	public static Connection getConnection() {
		
		try {
			Class.forName("org.postgresql.Driver");
			try {
				Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
				return con;
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return null;
		
	}

}
