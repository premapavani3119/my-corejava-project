package com.arrays;

public class ArraylengthApend {

	public static void main(String[] args) {
		int[] arr = { 123, 45, 2789 };

		for (int i = 0; i < arr.length; i++) {
			int num = arr[i];
			int count = 0;
			int temp = num;
			while (temp != 0) {
				count++;
				temp = temp / 10;
			}
			int n = num * 10 + count;
			System.out.println(n);
		}
	}
}
