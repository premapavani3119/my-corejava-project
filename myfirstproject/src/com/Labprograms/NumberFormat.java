package com.Labprograms;

import java.util.Arrays;

public class NumberFormat {

	public static void main(String[] args) {
		int num = 734895468;
		int arr[] = new int[9];
		int index = 0;
		int temp=0;
		while (num > 0) {
			int r = num % 10;
			arr[index] = r;
			num = num / 10;
			index++;
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j] > arr[j +1]) {
				temp = arr[j];
				arr[j] = arr[j + 1];
				arr[j+ 1] = temp;
				}
			}
			}
		System.out.println("After sort");
		for(int a :arr)
			System.out.print(a);
		
	// using builtin methods
		//Arrays.sort(arr);
		//System.out.println(Arrays.toString(arr));

	}

}
