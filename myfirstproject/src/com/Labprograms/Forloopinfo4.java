package com.Labprograms;

import java.util.Scanner;

public class Forloopinfo4 {
	 static Scanner sc = new Scanner(System.in);

static boolean isperfect( int n) {
	 int sum =0;
		for (int i = 1; i <=n/2; i++) {
			if (n % i == 0) {
				sum = sum + i;
				}
		}
		return sum==n;
	}

	public static void main(String[] args) {
		Forloopinfo4 o = new Forloopinfo4();
		for(int i =1; i<=1000;i++) {
		if(isperfect(i)) {
			System.out.println("perfect number are: "+i);
		}
		
		}
		
	}

}
