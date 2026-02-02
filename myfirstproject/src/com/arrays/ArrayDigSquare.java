package com.arrays;
//for even index reverse the array,for odd index multiply with 2,and square tge diagonal elements.

public class ArrayDigSquare {

	private static Object elseif;

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 },{13,14,15,16} };
		for (int i = 0; i < arr.length; i++) {
			//for even index reverse the row
			if (i % 2 == 0) {
				int start = 0;
				int temp = 0;
				int end = arr[i].length - 1;
				while (start < end) {
					temp = arr[i][start];
					arr[i][start] = arr[i][end];
					arr[i][end] = temp;
					start++;
					end--;
				}
				}
			// for odd index multiply with 2
		else {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = arr[i][j] * 2;
					}
			}
		}
		//for square the  diagonal elements
		for (int  i= 0; i< arr.length; i++) {
			arr[i][i] = arr[i][i] *arr[i][i];
		}

		for (int[] row : arr) {
			for (int element : row) {
				System.out.print(element + " ");
			}
			System.out.println();
			}
		}
}


