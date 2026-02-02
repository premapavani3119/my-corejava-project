package com.logicalstatements_if_else;

import java.util.Scanner;

public class Bank {
	 static Scanner sc = new  Scanner(System.in);
	 static int  initialbalance = 5000;
	 static int AWB;
	 static int wm = 0;
	 static void checkbalance() {
		 System.out.println(initialbalance);
	 }
	 static void depositmoney() {
		 System.out.println("Enter money for deposit :");
		 int dm = sc.nextInt();
		 int presentBalance = dm + initialbalance;
		 System.out.println(presentBalance);
		 
	 }
	 static void withdraw() {
		 System.out.println("Enter money for withdraw :");
		  wm = sc.nextInt();
		 if(wm>=initialbalance & wm<=0) {
			 System.out.println(" insufficient balance");
		 }
		 else {
			  AWB = initialbalance - wm;
			  System.out.println("Balance after with draw:"+AWB);
		 }
		 
	 }
	   static void exit() {
		 System.out.println("Thank you");
	 }
	

	public static void main(String[] args) {
		
		System.out.println("1-checkbalance");
		System.out.println("2-depositMoney");
		System.out.println("3-withdraw ");
		System.out.println("4-Exit");
		System.out.println("Enter choice: ");
		int ch = sc.nextInt();
		switch(ch) {
		case 1 -> checkbalance();
		case 2-> depositmoney();
		case 3-> withdraw();
		case 4->exit();
		default -> System.out.println("Invalid choice");
		
		}
	}

}
