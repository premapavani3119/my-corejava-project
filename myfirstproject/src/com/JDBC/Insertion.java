package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class Insertion {

	public static void main(String[] args) {
		Class.forName("com.mysql.cj.jdbc.Driver");
		 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdata","root","root");
		 statement s= con.createStatement("s.101,s.pavani,s.70");
	

}

