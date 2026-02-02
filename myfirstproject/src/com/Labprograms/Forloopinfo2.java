package com.Labprograms;

import java.util.Scanner;

public class Forloopinfo2 {
	Scanner sc = new Scanner(System.in);

	void numbers1_to_100() {
		System.out.println("1_to_100 method started");
		System.out.println("Enter number");
		int num = sc.nextInt();
		// sum = 0;
		for (int i = 0; i < num; i = i + 1) {
			System.out.print(i + " ");
		}
		System.out.println("\n1_to_100 method Ended");
	}

	void numbers100_to_1() {
		System.out.println("\n100 to1_method started");
		for (int i = 100; i > 0; i--) {
			System.out.print(i + " ");
		}
		System.out.println("\n100_to_1 Ended");
	}

	void evensum() {
		System.out.println("Enter number");
		int num = sc.nextInt();
		int sum = 0;
		for (int i = 0; i <= num; i = i + 2) {
			System.out.print(i + "");
			sum = sum + i;
		}
		System.out.print("\nsum of even number is : ");
		System.out.println(sum);
		System.out.println("evensum method Ended");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Main method started!!");
		Forloopinfo2 o = new Forloopinfo2();
		o.numbers1_to_100();
		o.numbers100_to_1();
		o.evensum();
		sc.close();

	}
}
