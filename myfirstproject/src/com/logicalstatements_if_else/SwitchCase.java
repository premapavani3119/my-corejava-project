package com.logicalstatements_if_else;

import java.util.Scanner;

public class SwitchCase {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome To the cricket world!!");
		System.out.println("Enter the jercy number");
		int j = sc.nextInt();
		switch (j) {
		case 3:
			System.out.println("crickter Name is mithaliraj");
			break;
		case 7:
			System.out.println("crickter Name is Harmanpreet");
			break;
		case 18:
			System.out.println("crickter Name is  smriti");
			break;
		case 5:
			System.out.println("crickter Name is Jemii");
			break;
		default:
			System.out.println("Entered jercy number not found");
		}
	}
}
