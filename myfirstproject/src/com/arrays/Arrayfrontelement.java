package com.arrays;

public class Arrayfrontelement {

	public static void main(String[] args) {
		int[] arr = { 124, 678, 984, 345 };
		int r;
		int n;
		
		for (int i = 0; i < arr.length; i++) {
			r = 0;
			n = arr[i];
			r = arr[i] % 10;
			n = n / 10;
			r = (r * 100) + n;
			System.out.println(r);
			System.out.println();
		}
	}
}
