package com.arrays;

import java.util.Scanner;

public class Bubblesort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr1 = { 20, 40, 12, 4, 3 };
		// int [] arr = new int[5];

		int temp = 0;

		/*
		 * System.out.println("Enter the array elements:"); for(int i
		 * =0;i<arr.length;i++) { arr[i]= sc.nextInt(); }
		 */
		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr1.length - 1 - i; j++) {
				if (arr1[j] > arr1[j + 1]) {
					temp = arr1[j];
					arr1[j] = arr1[j + 1];
					arr1[j + 1] = temp;
				}
			}
		}
		System.out.println("After  buble sort");
		for (int a : arr1)
			System.out.println(a);

	}
}
