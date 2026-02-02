package com.Pattrens;

import java.util.Scanner;

public class Pattern3 {
	void p1(char c) {
		for(char i='a';i<='e';i++) {
			for(char j ='a';j<=i;j++) {
				System.out.print(j);
			}
		
		System.out.println();
		}
		
	}
	void p2(int n) {
		for(int i = 1;i<n;i++) {
			for(int j =1;j<=i;j++) {
				if(i ==1 ||i==n ||j==1|| j==n) {
					System.out.print("* ");
				}
				else{
					System.out.println(" ");
				}
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the  char: ");
		char c = sc.next().charAt(0); 
		Pattern3 obj = new Pattern3();
		obj.p1(c);
		System.out.println();
		obj.p2(c);
		sc.close();
	}

}
