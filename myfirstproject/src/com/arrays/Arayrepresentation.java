package com.arrays;

public class Arayrepresentation {

	public static void main(String[] args) {
		int[][] arr = new int[3][5]; // 0,1,2 -->0,1,2
		/*System.out.println(arr.length);// 3 columns
		System.out.println(arr[0].length); // for 0th row having 3 columns
		System.out.println(arr[1].length); // for 1st row having 3 columns
		System.out.println(arr[2].length);*/ // for 2nd row having 3 columns
		arr[0][0] =19;
		arr[1][1] =19;
		arr[2][2] =19;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
