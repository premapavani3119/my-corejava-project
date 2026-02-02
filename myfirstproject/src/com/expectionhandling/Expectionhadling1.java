package com.expectionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Expectionhadling1 {
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
//		int a = 10;
//				int b = 0;
////***Arthamatic Expection
//	try {
//		System.out.println(a / b);
//	} catch (ArithmeticException e) {
//		System.out.println(e.getMessage());
//		System.err.println(e.getStackTrace());
//		}
		
//nullpointexpection		
		
// 	String s1 = "abcd";
// 	String s2 =null;
// 	try { 
// 		System.out.println(s1.length());
// 		System.out.println(s2.length());
// 	}catch(NullPointerException e) {
// 		System.out.println(e.getMessage());
// 		System.err.println(e.toString());
//
// 		}
		
		// StringIndexOutOfBoundsException
//		String str = "java";
//		try {
//			System.out.println(str.charAt(4));
//			System.out.println(str.charAt(7));
//			
//		}catch(StringIndexOutOfBoundsException e) {
//			System.out.println(e);
//		}
		
		
		// Inputmismatch Expection
//		System.out.println("Enter num value: ");
//		Scanner sc =new Scanner( System.in);
//		try {
//			int num = sc.nextInt();
//		}catch(InputMismatchException e) {
//			System.out.println(e);
//		}
		
		
	//	NumberFormat Expection
		
		String s = "abcd";
		try {
			int n = int(s);
		}catch(NumberFormatException e) {
			System.out.println(e);
		}
 	
 		
	 
	}
}

