package com.arrays;

//jacked array is defined as array inside the array with different size.
import java.util.Scanner;

public class Jakedarray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[2][];

		arr[0] = new int[3]; // 0,1,2
		arr[1] = new int[4]; // 0,1,2,3
		// take from the scanner class
		System.out.println("Enter the elements for 0th row:");
		for (int i = 0; i < arr[0].length; i++) {
			arr[0][i] = sc.nextInt();
		}
		System.out.println("Enter the elements for 1 st row:");

		for (int j = 0; j < arr[1].length; j++) {
			arr[1][j] = sc.nextInt();
		}

		/*
		 * manuaaly declare values arr[0][0] = 10; arr[0][1] = 20; arr[0][2] = 30;
		 * 
		 * arr[1][0] = 40; arr[1][1] = 50; arr[1][2] = 60; arr[1][3] = 70;
		 */

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " |");
			}
			System.out.println();
		}
	}
}
