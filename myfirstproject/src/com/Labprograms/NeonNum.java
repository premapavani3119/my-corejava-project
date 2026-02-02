/*Magic Number in Mathematics (Recursive Sum of Digits): 
	A number is considered a "magic number" if, when its digits are repeatedly summed until a single digit remains, 
	that single digit is 1.
Example: For the number 28: 2+8=10. 
Then,1+0=1 
Since the final single digit is 1, 28 is a magic number*/




package com.Labprograms;

import java.util.Scanner;

public class NeonNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int sum = 0;
		int squar = n * n;
		while (squar != 0) {
			int r = squar % 10;
			squar = squar / 10;
			sum = +r; // sum = sum+r;
		}
		if (squar == sum) {
			System.out.println("it is neon number");
		} else {
			System.out.println("it is not neon number");
		}
	}
}
