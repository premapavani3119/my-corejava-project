package com.languagefundamentals;

public class Constructor1 {
	String name;
	int rollno;
	int marks;
	
	
	Constructor1(Constructor1 c1,int marks){
		this.name = c1.name;
		this.rollno = c1.rollno;
		this.marks = marks;
	}
	
	public Constructor1(String name,int rollno,int marks) {
		this.name = name ;
		this.rollno = rollno; 
		this.marks = marks;
		
	}
	void display() {
		System.out.println(name);
		System.out.println(rollno);
		System.out.println(marks);
		
	}

	public static void main(String[] args) {
		Constructor1 c1 = new Constructor1("pavani",32,70);
		// this is copy constructor
		Constructor1 c2 = new Constructor1(c1,50);
		c1.display();
		c2.display();
		
		
		
	
	}

}
