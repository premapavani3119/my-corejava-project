package com.Pattrens;

import java.util.Scanner;
public class Pattern2 {
void p1(int n) {
			int stars=0;
			for(int i = 1;i<=n;i++) 
			{
				for(int j = 1;j<=stars;j++) {
					System.out.print("* ");
				}
				System.out.println('*');
				if(i<4) {
					stars= stars+1;
					}
				else {
					stars = stars - 1;
					}
			}
			}
		




public static void main(String[]args){
Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of Rows:");
		int n = sc.nextInt();
		Pattern2  obj = new Pattern2();
		obj.p1(n);
}
}
