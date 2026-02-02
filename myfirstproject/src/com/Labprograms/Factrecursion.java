package com.Labprograms;
import java.util.Scanner;

public class Factrecursion {
	static Scanner sc= new Scanner(System.in);
	static int fact(int n) {
		if(n== 0 || n==1) {
			return 1;
		}
		return n * fact(n - 1);
	}

	public static void main(String[] args) {
		System.out.println("Enter the number: ");
		int  n = sc.nextInt();
		int f = fact(n);
		System.out.println(f);
		
	}

}
