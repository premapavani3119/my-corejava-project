package com.javaintro;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Sum obj = new Sum();
		//call addition method
		obj.sumofnumbers(sc);
		//call reverse method
		System.out.println("Enter the string");
		String name = sc.next();
		String reversed = reverse(name);
		System.out.println("Reversed String is: " + reversed);
		sc.close();
		}
	// instance method for addition  
	public void sumofnumbers(Scanner sc) {
		System.out.println("Enter the 1st number: ");
		int a = sc.nextInt();
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		int c = a+b;
		System.out.println("addition of two numbers:" + c);
		}
	// static method for reverse a string
	public static String reverse( String str) {
		String reversed = "";
		for(int i = str.length() - 1 ;i>=0 ;i--)
		{
			reversed  += str.charAt(i);
	    }
		return reversed;
		//obj.sumofnumbers();
		}

}
