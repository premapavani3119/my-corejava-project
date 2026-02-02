package com.arrays;

public class Arraynumbersum {

	public static void main(String[] args) {
		int [] arr = { 12,16,15,18};
		int sum =0;
		for(int i =0;i<arr.length;i++) {
			System.out.print(arr[i]+ " ");
		}
			for(int j = 0;j <arr.length;j++) {
			int r =arr[j] % 10;
				arr[j] = arr[j] /10;
				sum =r+arr[j];
				System.out.print(sum + " ");
			}
	}
}
			
	
