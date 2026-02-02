
package com.Labprograms;
import java.util.Scanner;

public class Leepyear {

	public static void main(String[] args) {
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter the number  to check : ");
		int n = sc.nextInt();
		if(n % 4 == 0) {
			System.out.println("it is leap year");
		}
		else {
			System.out.println("not leap year");
		}
		

	}

}
