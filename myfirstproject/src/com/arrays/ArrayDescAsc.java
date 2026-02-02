package com.arrays;

public class ArrayDescAsc {

	public static void main(String[] args) {
		int[] arr = { 13, 8, 2, 12, 90, 7, 3, 1,15};
		int temp = 0;
		int mid = arr.length / 2;
		// first half  asending sorting
		for (int i = 0; i <arr.length; i++) {
			for (int j= 0; j< mid- 1; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		//second half desending
		for (int i = mid ; i < arr.length-1; i++) {
			for (int j =mid; j < arr.length-1; j++) {

				if (arr[j] <arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		for (int a : arr) {
			System.out.println(a);
		}
	}

}
