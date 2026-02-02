package com.Pattrens;

import java.util.Scanner;

public class Numberpattern{
	void p5(int n) {
		for(int i =1;i<=n;i++) {
			//  forloop for spaces
			for(int j =n;j>=i;j--) {
			System.out.print(" ");
			}
			for(int k= 1;k<=i;k++) {
			System.out.print(i +" ");
			}
		System.out.println();
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n= sc.nextInt();
		Numberpattern obj = new Numberpattern();
		obj.p5(n);
	}
}

		
			
		
	
