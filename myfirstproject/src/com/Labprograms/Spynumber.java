package com.Labprograms;
//spy is defined sumof numbers  and productof number is quals then number is called spy number

import java.util.Scanner;

public class Spynumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int r = 0;
			int sum =0;
			int product=0;
			while (n != 0) {
				r = n % 10;
				n = n / 10;
				sum = +r; // sum = sum+r;
		product = sum* r;
			}
			if(sum==product) {
				System.out.println("num is spy");
			}
			else{
				System.out.println("num is not spy");

			}
				
		

	}

}
