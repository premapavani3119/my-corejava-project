package com.Labprograms;
import java.util.Scanner;

public class Fibonacciseries {
	Scanner sc = new Scanner(System.in);

	void fibonacci() {
		System.out.println("Enter how many iterations");
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int sum = 0;
		System.out.print(a + " " + b + " ");
		for (int i = 1; i < n; i++) {
			int c = a + b;
			a = b;
			b = c;
			sum = sum +c;
			
			System.out.print(" " + c);
		}
		System.out.println("\nsum of fibonacci series: "+ sum);
	}

	public static void main(String args[]) {
		Fibonacciseries o = new Fibonacciseries();
		o.fibonacci();
	}
}
