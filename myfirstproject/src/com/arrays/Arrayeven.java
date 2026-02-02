package com.arrays;

public class Arrayeven {

	public static void main(String[] args) {
		int[] arr = {10,27,39,48,50};
		System.out.println("Even numbers are");
		for(int i =0;i<arr.length;i++) {
			if(arr[i] % 2==0) {
				System.out.println(arr[i]);
				}
		}
		System.out.println();
		System.out.println("odd numbers are: ");
			for(int j=0;j<arr.length;j++) {
				if(arr[j] % 2==1) {
					System.out.println(arr[j]);
					
				}
				
			}
			
		}
	}



