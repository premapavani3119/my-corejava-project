//Reflection API : accesing class from primary memory to secondary memory
package com.expectionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


;

public class Extractdatafromsql {
	public static void main(String[] args) throws ClassNotFoundException, SQLException{
	//step1: Loading  the SQL Driver  class
	System.out.println("main method starded!!");
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("class loaed succesfully");
	
	//step2: Establish  the Database connection
	Connection  con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysqlworkspace", "root","root");
	System.out.println("successfully connecting to the DB");
	
	//step3: create a statement object to communicate with database
	Statement st = con.createStatement();
	
	//step4: create a Resultset to read the data.
	ResultSet rs =st.executeQuery("select * from dept");
	while(rs.next()) {
		System.out.println(rs.getInt(1));
		System.out.println(rs.getString(2));
		System.out.println(rs.getString(3));
	//	System.out.println(rs.getInt(4));
		System.out.println("*******");
		}
	//step5: close all the connection.
	st.close();
	rs.close();
	
	
	System.out.println("main method ended");
}
	

}
