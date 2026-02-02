package com.languagefundamentals;
//Batch 67 : Assignment


//Write a Java program with four methods (sub, mul, add, and div).

/*Each method takes two integer arguments.

The first method reads two numbers from input and performs subtraction.

The result of each method becomes the first argument of the next method.

Each method asks the user for a new number as the second argument for the next method.

Finally, display all intermediate results.*/


import java.util.Scanner;

public class Methods2 {
	static Scanner sc = new Scanner(System.in);
	static int a;
	static int b;

	void add(int a, int b) {
		System.out.println("Enter a value value of a : ");
		a = sc.nextInt();
		System.out.println("enter the value of b: ");
		b= sc.nextInt();
		int x = a + b;// first value of sub method
		System.out.println("sum of two numbers is: " + x);
		System.out.println("The first number is  "+x);
		System.out.println("enter the second number for subtraction: ");
		int y = sc.nextInt();// store y value ... this is second value of sub method
		
		sub(x, y);
	}
 
	void sub(int x, int y) {
		int diff = x - y;//  diff is first value for mul method.
		System.out.println("diff of numbers : " + diff);
		System.out.println("Enter the  second number for multiplication:  ");
		   
		int m1 = sc.nextInt();// m1 is the second value for mul method.
		mul(diff,m1);

	}
	void mul(int m1, int m2) {
		int mul = m1 * m2;
		System.out.println("multiplication of two numbers is : " + mul);
		System.out.println("Enter the 2nd number for divition: ");
		int d2 = sc.nextInt();
		div(mul,d2);
	}
	void div(int d1,int d2) {
		int div = d1 / d2;
		System.out.println("divition of  2 numbers is: " + div);
		System.out.println("Enter the 2nd number for modlus divition:");
		int mod2 = sc.nextInt();
		modlus(div,mod2);
	
	}
	void modlus( int mod1, int mod2) {
		int modlus = mod1 % mod2;
		System.out.println("modlus divition of 2 numbers is :" +modlus);
	}
	public static void main(String[] args)
	{
		Methods2 obj = new Methods2();
		obj.add(a,b);
		
		
	}
}
	

