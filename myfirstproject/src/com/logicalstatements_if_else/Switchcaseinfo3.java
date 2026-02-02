package com.logicalstatements_if_else;

import java.util.Scanner;

public class Switchcaseinfo3 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("1->Addition");
		System.out.println("2->Subtraction");
		System.out.println("3->multiolication");
		System.out.println("4->divition");
		System.out.println("5->modlus");

		int r = 0;
		System.out.println("Enter A number");
		int a = sc.nextInt();
		System.out.println("Enter B number");
		int b = sc.nextInt();
		System.out.println("Enter symbl: ");
		String symbl = sc.next();

		switch (symbl) {
		case "+" -> r = a + b;
		case "-" -> r = a - b;
		case "*" -> r = a * b;
		case "/" -> r = a / b;
		case "%" -> r = a % b;
		default -> System.out.println("Invalid symbl");
		}
		System.out.println(r);
	}
}
