package com.arrays;

public class ZerosAtLast {
	public static void main(String[] args) {
		int temp =0;
		int arr[] = { 1, 2, 5, 0, 5, 0, 3, 5, 0 };
		for(int r: arr) {
			//System.out.print(r + " " );
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length-1; j++) {
				if (arr[j] == 0) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}

			}
			System.out.print(" ");
		System.out.print(arr[i] + temp);
		}
	}
}
		
		


