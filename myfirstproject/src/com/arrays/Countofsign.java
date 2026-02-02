package com.arrays;

public class Countofsign {

	public static void main(String[] args) {
		int[] arr = { -10, -3, 4, -9, 0, -30, 0 };
		int posi = 0, negi = 0, zero = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				posi++;
			} else if (arr[i] < 0) {
				negi++;
			} else {
				zero++;
			}
		}

		System.out.println("positive numbers are:" + posi);
		System.out.println("Negative number:" + negi);
		System.out.println("zero numbers:" + zero);

	}
}
