package com.arrays;

import java.util.Scanner;

public class Primenumofanarray {
	static void primenum() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size of an Array: ");
		int size = sc.nextInt();
		int[] arr = new int[size];

		System.out.println("Enter the array elements:");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Prime numbers are: ");
		for (int i = 1; i < size; i++) {
			int n = arr[i];             // for (int n : arr) { using for each loop
			boolean primecheck = true;
			if (n <= 1) {
				primecheck = false;
			}
			for (int i1 = 2; i < n; i++) {
				if (n % i == 0) {
					primecheck = false;
					break;
				}
			}

			if (primecheck) {
				System.out.println(n);

			}
		}
	}

	public static void main(String[] args) {
		primenum();
	}

}
