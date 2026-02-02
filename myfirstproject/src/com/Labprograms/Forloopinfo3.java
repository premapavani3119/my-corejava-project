package com.Labprograms;

import java.util.Scanner;

public class Forloopinfo3 {
	static Scanner sc = new Scanner(System.in);

	void perfectnum() {

		System.out.println("\nEnter a number To find factors: ");
		int f = sc.nextInt();
		int sum = 0;
		System.out.print("Factors are: ");
		for (int i = 1; i < f; i++) {
			if (f % i == 0) {
				sum = sum + i;

				System.out.print(i + " ");
				}
			}
		if (sum == f) {
			System.out.println("it is perfect number!!");
		} else {
			System.out.println("it is not perfect number");
		}
	}

	void Table() {
		System.out.println("\nEnter table umber:");
		int n = sc.nextInt();
		System.out.println("\nEnter number no of iterations");
		int num = sc.nextInt();
		for (int i = 1; i <= num; i++) {
			System.out.println(n + "X" + i + " = " + n * i);
		}
	}
	public static void main(String[] args) {
		Forloopinfo3 obj = new Forloopinfo3();
		obj.perfectnum();
		obj.Table();
	}

}
