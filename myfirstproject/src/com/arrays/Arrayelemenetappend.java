package com.arrays;
//sum of the array elements  is append to end

//123... sum = .... then..1236.

public class Arrayelemenetappend {
	public static void main(String[] args) {
		int[] arr = { 123, 143, 157, 193, 117 };
		int sum = 0;
		int r;
		for (int i = 0; i < arr.length; i++) {
			int temp = arr[i];
			while (temp != 0) {
				r = temp % 10;
				sum = sum + r;
				temp = temp / 10;
			}
			if (sum < 10) {
				arr[i] *= 10;
			} else if (sum < 100) {
				arr[i] *= 100;
			}

			arr[i] = arr[i] + sum;
			sum = 0;
		}

		for (int a : arr) {
			System.out.println(a);
		}
	}

}
