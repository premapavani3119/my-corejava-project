package com.Labprograms;

import java.util.Scanner;

public class Sumofnumbers {
	static Scanner sc = new Scanner(System.in);

	int sum(int n) {
		int sum = 0;
		int r = 0;
		while (n != 0) {
			r = n % 10;
			n = n / 10;
			sum = sum + r;
		}
		return sum;
	}

	static int reversenum(int num) {
		int sum = 0;
		int r = 0;
		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sum = sum * 10 + r;
		}
		return sum;

	}

	public static void main(String[] args) {
		Sumofnumbers o = new Sumofnumbers();
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		int s = o.sum(n);// instance method calling
		System.out.println("sum of digits is :" + s);

		int rev = reversenum(n);
		System.out.println("reverse of given number is :" + rev);

	}

}
