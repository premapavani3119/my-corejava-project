package com.arrays;
/* wap program tp print if array postion is even number multiply with 2
 *  and position is odd square that number*/

public class Arrayinfo {

	public static void main(String[] args) {
		int arr[] = { 2, 7, 6, 5, 6 };
		int r = 0;
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				int rel = arr[i] * 2;
				System.out.println(rel);
			}

			else {
				int rel1 = arr[i] * arr[i];
				System.out.println(rel1);
			}

		}

	}

}
