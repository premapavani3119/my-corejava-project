package com.languagefundamentals;

import java.util.Scanner;

public class Book1 {
	public Book1() {  // constructor creation.
		Scanner sc=new Scanner(System.in);
	  System.out.println("enter  the Bookid:");
	  Bookid= sc.nextInt();
	  System.out.println("enter  the title:");
	  title=sc.next();
	  System.out.println("enter  the  Author Name:");
	  Author = sc.next();
	}
	 int Bookid ;
	 String title;
	 String Author= "pavani";
	 double Initialprice;
	 double DP;
	 double finalprice;
	  int Dscount =  15;
	  void m1() {
		  Scanner sc=new Scanner(System.in);
		  System.out.println("enter  the Bookid:");
		  Bookid= sc.nextInt();
		  System.out.println("enter  the title:");
		  title=sc.next();
		  System.out.println("enter  the  Author Name:");
		  Author = sc.next();
	  }
	  
	void display() {
//	double Initialprice;
//	double finalprice;
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value Initialprice :");
	Initialprice= sc.nextInt();
	
	DP = Initialprice * 0.15;
	finalprice = Initialprice  - DP;
	System.out.println("initial price: " + Initialprice);
	System.out.println("After discount price : " + finalprice);
	
	 }
	public static void main(String[] args) {
	Book1  ob = new Book1();
	Book1 ob1 = new Book1();
	ob.display();
	ob.display();
	//ob.m1();

		
	
		
	}

}


	
	
