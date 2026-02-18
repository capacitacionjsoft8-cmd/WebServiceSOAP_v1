package com.sregion.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseConnection {
	
	private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
	
	private static final String USER = "system";
	private static final String PASS = "Astrix12";
	
	public static Connection getConnection() throws Exception{
		Class.forName("oracle.jdbc.driver.OracleDriver");
		return DriverManager.getConnection(URL,USER,PASS);
	}
	
}