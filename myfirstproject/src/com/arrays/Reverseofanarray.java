package com.arrays;

public class Reverseofanarray {
public static void main(String[] args) {
	int arr[] = {2,4,5,6};
	int leftend = 0;
	int rightend= arr.length-1;
	int temp =0;
	while(leftend<rightend) {
		temp =arr[leftend];
		 arr[leftend]=arr[rightend];
		 arr[rightend]=temp;
		 leftend++;
		 rightend--;
		 }
	System.out.println("Reversr of an array: " );
	for(int n:arr) {
		System.out.print(n + " ");
	}
}

	
	
	
	
	
	
	
	
	
	
		/*int arr[] = { 12, 34, 17, 19, 20 };
		for (int i = arr.length - 1; i > 0; i--) {
			System.out.print(arr[i] + " ");
		}*/
	}


