package com.package1;

public class Jvm {

	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("java.lang.String");
		System.out.println("java is simple");
		Class.forName("com.mysql.jdbc.Driver");
		System.out.println("loadng driver");
		
		
	}

}
                                                    