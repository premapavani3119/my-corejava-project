package com.languagefundamentals;

import java.util.Scanner;

public class Methods4 {
	Scanner sc = new Scanner(System.in);
	
	int addition(){
		System.out.println("Enter the value of a: ");
		int a = sc.nextInt();
		System.out.println("Enter the value of b: ");
		int b = sc.nextInt();
		int add= a + b;
		return add;

		}
	 double subtraction() {
		System.out.println("Enter the value of x: ");
		int x = sc.nextInt();
		System.out.println("Enter the value of y: ");
		int y  =  sc. nextInt();
		double diff = x - y;
		return diff;
	}
		
		public static void main(String[] args) {
			Methods4 o =new Methods4();
			System.out.println("Main method started!!");
			int add =o.addition();
			double diff= o.subtraction();
			System.out.println("Addition of two numbers is:" +add);
			System.out.println("Subtraction of two numbers is: " + diff);
			System.out.println("multliplication of  add & sub is : " + (add * diff));
			
			
		}	
	}
	

