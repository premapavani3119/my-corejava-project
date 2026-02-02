package com.javaintro;

public class Student {
	//insatnce variables
	String studentname ;
	int studentid;
	//static variables
	static  String cname = "g";
	static int collegecode=11;
	//instance method
	void show() {
		System.out.println(cname);
		System.out.println(collegecode);
		System.out.println(studentname);
		System.out.println(studentid);
		display(); // we can call static method inside the instance method
		}
	//static method
	static void display() {
		System.out.println(cname);

	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Student s1 = new Student();
		//s1.show();
	
		s1.studentname ="pavani";
		s1.studentid = 01;
		s1.show();
		//student2 infoStudent s2 = new Student();
		
		
		
		

	}

}
