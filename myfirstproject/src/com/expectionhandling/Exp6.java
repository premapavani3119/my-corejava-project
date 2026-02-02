package com.expectionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Exp6 {

	public static void main(String[] args) throws ClassNotFoundException,SQLException{
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection  con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysqlworkspace", "root","root");
		}catch(ClassNotFoundException|SQLException e ) {
			System.out.println(e);
			System.out.println("class loaded succesfully");
			}
	}

}
