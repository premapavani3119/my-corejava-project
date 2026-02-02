package com.arrays;

public class Arraysum {
	static void arraysummethod() {
		int[] arr = { 20, 45, 23, 58, 20, 40 };
		int sum = 0;
		int avg = 0;
		for (int n : arr) {
			sum += n;
			avg = sum / 6;
		}
		System.out.println("sum of numbers is: " + sum);
		System.out.println("Avg of numbers is: " + avg);
	}

	public static void main(String[] args) {
		arraysummethod();
	}

}
