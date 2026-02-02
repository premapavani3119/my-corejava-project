package com.languagefundamentals;

import java.util.Scanner;

public class Tickets {
	Scanner sc = new Scanner(System.in);
	String moviename;
	int no_oftickets;
	int price;
	static String Theatrename = "IMAX";

	/*void calculatetotal() {                                  // no return type
		int income = no_oftickets * price;
		System.out.println("Total income : " + income);*/
		
		int cal(){                                         // with return type.
		  return no_oftickets * price;
		
	}

	static void display() {
		System.out.println("Theatrename : " + Theatrename);
		System.out.println("--------------------");
	}

	void show() {
		System.out.println("Enter the movie name:");
		 moviename = sc.next();
		System.out.println(" Enter Ticket price : ");
		price =sc.nextInt();
		System.out.println("Enter the  no .of  sold tickets:");
		no_oftickets = sc.nextInt();
		// System.out.println("total income : " + calculatetotal());

	}

	public static void main(String[] args) {
		Tickets o = new Tickets();
		display();
		o.show();
		o.cal();
		//o.calculatetotal();
		int income  = o.cal();
		System.out.println("total income : " + income);
		
		
	}
}