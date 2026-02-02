package com.Labprograms;
/*An Armstrong number is a number that is equal to the sum of its own digits, 
each raised to the power of the total number of digits.
For example, 153 is an Armstrong number because it has three digits, 
and \(1^{3}+5^{3}+3^{3}=1+125+27=153\)
the below code work only for 3 digits number */

import java.util.Scanner;

public class Armstrongnum2 {

	static boolean isArmstrong(int n) {
		int sum = 0;
		int temp = n;
		while (temp > 0) {
			int r = temp % 10;
			sum = sum + (r * r * r);
			temp = temp / 10;
		}
		return sum == n;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check: ");
		int n = sc.nextInt();
		if(isArmstrong(n)) {
			System.out.println("it is armstrong num");
		}
		else {
			System.out.println("it is not armstromg");
		}
	}
}
