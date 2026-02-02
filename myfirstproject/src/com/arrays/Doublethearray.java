package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Doublethearray {

	public static void main(String[] args) {
		/*Scanner sc = new Scanner(System.in);
		//int n = sc.nextInt();
		//int arr1[] = new int[3];
		int arr[] = {1,2,3};
		for (int i = 0; i < arr.length-1; i++) {
			//arr[i] = sc.nextInt()
			for(int a: arr) {
				System.out.print(a);
			}
		}
	}
}*/
//another approach
		int arr[] = {1,2,3};
			int [] darray = new int[2 * arr.length];
			for (int j = 0; j < darray.length; j++) {
				darray[j] = arr[j % arr.length]; // cycles through arr indices and fills darray.
			}
			for(int a: darray) {
				System.out.print(a);
			}
	}
}
			//System.out.println(Arrays.toString(darray));
		
	

