package com.arrays;

public class Reapetednum {

	public static void main(String[] args) {
		int arr[] = { 122, 12,123,1234};
		int r = 0;
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			while(arr[i]>0) {
				r = arr[i] % 10;
				arr[i] = arr[i] / 10;
				if (r == 2) {
					count++;
				}
			}
			

		}
		System.out.println(2 +  " Repeated " + count  + " Times");

	}

}
