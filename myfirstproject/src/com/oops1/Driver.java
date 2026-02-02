package com.oops1;

public class Driver {
public static void main(String[] args) {
	// here  in above line 7,8 are parent class reference and child class object.
		LibraryMember d1 = new LibraryMember("pavani",5); // overriden methods are called using child class objects only
		LibraryMember d2 = new StudentMember("meghana",6);
		LibraryMember d3 = new PremiumMember("agam",4);
		
		
		//d1.setName("pavani");
		//d1.setBarrowedbooks(5);
	 double price = d1.calculatefee();
		System.out.println( "name : " + d1.name);
		System.out.println("Barrowed Books: " + d1.barrowedbooks);
		System.out.println("Total book price  for student: " + d2.calculatefee());
		System.out.println(" Total book price for primum members : "+ d3.calculatefee());
		
	}

}
