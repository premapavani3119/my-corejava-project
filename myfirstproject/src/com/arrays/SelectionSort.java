package com.arrays;

public class SelectionSort {
	public static void main(String args[]) {
		int[] arr = { 30, 40, 56, 70 };
		int temp = 0;
		for (int i = 
				0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int min = i;
				if (arr[j] < arr[min]) {
					min = j;
				}
				temp = arr[min];
				arr[min] = arr[i];
				arr[i] = temp;
			}
		}
		for (int a : arr) {
			System.out.println(a);
		}
	}
}

