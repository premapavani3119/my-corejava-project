package com.logicalstatements_if_else;
//nested switch case means switch case inside the switch case is called nested switchcase..

import java.util.Scanner;

public class SwitchCase2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the department numbers:");
		// System.out.println("cse --- dept");
		// System.out.println("ECE --- dept");
		int dept = sc.nextInt();

		System.out.println("Enter the year");
		int year = sc.nextInt();

		switch (dept) {
		case 1 -> {
			System.out.println("CSE dept");

			switch (year) {
			case 1 -> System.out.println("subjects for 1st students:python,chemistry");
			case 2 -> System.out.println("subjects for 2year students: Advanced AI,core java");
			default -> System.out.println("invalid year");
			}
		}
		case 2 -> {

			System.out.println("ECE dept");

			switch (year) {
			case 1 -> System.out.println("subjects for 1st students: electronics,embaded sys");
			case 2 -> System.out.println("subjects for 2year students: Advanced electronics,core electronics");
			default -> System.out.println("invalid year");
			}
		}
		}
	}

}
