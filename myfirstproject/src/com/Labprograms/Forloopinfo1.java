package com.Labprograms;
import java.util.Scanner;

public class Forloopinfo1 {
	static Scanner sc = new Scanner(System.in);
	void upper() {
		 int pos = 1;
		for(char c = 'A'; c<= 'Z'; c++) {
			System.out.println(c+ "->" +pos);
			pos ++;
		}
	}
	void lower() {
		int pos=0;
		for(char c = 'a'; c<='z'; c++) {
			System.out.println(c+ "->" +pos);
			pos ++;
		}
	}
	static int fact() {
		System.out.println("Enter number: ");
		int num = sc.nextInt();
		int fact = 1;
		for (int i = 1; i <=num; i++) {
			fact = fact * i;
		}
		return fact;
	}
	public static void main(String[] args) {
		
		Forloopinfo1 o = new Forloopinfo1();
		int f =fact();// storing fact() method value into f.
		System.out.println("factorial of number is : "+ f);
		o.upper();
		o.fact();


	
		
		
		}
	}

