package com.Labprograms;

import java.util.Scanner;

public class Strongnumber {
	int sum = 0;

	void snum(int n) {
		int temp = n;
		while (temp > 0) {
			int r;
			int fact = 1;
			r = temp % 10;
			//temp = temp / 10;
			for (int i = 1; i < r; i++) {
				fact = fact * i;
			}
			temp = temp / 10;
			sum = sum + fact;
			if (sum == n) {
				System.out.println("it is stromg number");
			} else {
				System.out.println("it is not strong number");
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num: ");
		int n = sc.nextInt();
		Strongnumber obj = new Strongnumber();
		obj.snum(n);

	}

}
