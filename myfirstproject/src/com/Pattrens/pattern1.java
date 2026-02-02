package com.Pattrens;

import java.util.Scanner;

public class pattern1 {
	void p1(int n) {
		System.out.println("Right-angled traingle pattern");
		//forloop for rows
		for (int i = 1; i <= n; i++) {
			// forloop for columns
			for (int j = 1; j <=i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	void p2(int n) {
		System.out.println("Reverse Right-angled traingle pattern");
		for(int i=1;i<=n;i++) {
			for(int j =6;j>=i;j--) {
				System.out.print("* ");
			}
		System.out.println();
		}
	}
	void p3(int n) {
		System.out.println("Lift-angled traingle pattern");
		for(int i =1;i<=n;i++) {
			//  forloop for spaces
			for(int j =6;j>=i;j--) {
			System.out.print(" ");
			}
			for(int k= 1;k<=i;k++) {
			System.out.print("*");
			}
		System.out.println();
		}
	}
	void p4(int n) {
		System.out.println("Reverse Left-angled traingle pattern");
		System.out.println();
		for(int i =1;i<=n;i++) {
			for(int j =6;j>=i;j--) {
			System.out.print("* ");
			}
			for(int k= 1;k<=i;k++) {
			System.out.print("");
			}
		System.out.println();
		}
	}
	void p5(int n) {
		System.out.println("Piramid Shape pattern");
		for(int i =1;i<=n;i++) {
			//  forloop for spaces
			for(int j =6;j>=i;j--) {
			System.out.print(" ");
			}
			for(int k= 1;k<=i;k++) {
			System.out.print("* ");
			}
		System.out.println();
		}
	}
	void p6(int n) {
		System.out.println("Reverse Piramid Shape pattern");
		for(int i =1;i<=n;i++) {
			//  forloop for spaces
			for(int j =6;j>=i;j--) {
			System.out.print("*");
			}
			for(int k= 1;k<=i;k++) {
			System.out.print(" ");
			}
		System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		pattern1 obj = new pattern1();
		int n = sc.nextInt();
		obj.p1(n);
		System.out.println();
		obj.p2(n);
		System.out.println();
		obj.p3(n);
		System.out.println();
		obj.p4(n);
		System.out.println();
		obj.p5(n);
		System.out.println();
		obj.p6(n);
		
	}
}
