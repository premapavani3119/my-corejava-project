/*Magic Number in Mathematics (Recursive Sum of Digits): A number is considered a "magic number" if, when its digits are repeatedly summed until a single digit remains, that single digit is 1.              Example:      For the number 19: \(1+9=10\). Then, \(1+0=1\). Since the final single digit is 1, 19 is a magic number. For the number 28: \(2+8=10\). Then, \(1+0=1\). Since the final single digit is 1, 28 is a magic number.


package com.Labprograms;

import java.util.Scanner;

public class Magicnumber {
	static void magicnum(int n) {
		int r = 0;
		while (n > 9) {
			int sum = 0;
			while (n != 0) {
				r = n % 10;
				n = n / 10;
				sum = sum + r; // sum = sum+r;
			}
			n = sum;
			
		}
		if (n == 1) {
			System.out.println("it is magic number");
		} else {
			System.out.println("it is not magic number");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Magicnumber o = new Magicnumber();
		System.out.println("Enter the number");
		int n = sc.nextInt();
		o.magicnum(n);

	}
}
