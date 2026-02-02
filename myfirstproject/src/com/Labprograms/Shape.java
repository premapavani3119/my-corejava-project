package com.Labprograms;

import java.util.Scanner;

public class Shape extends Rectangle {
Scanner sc = new Scanner(System.in);
Shape(int len,int width){ // constracture
super(len,width);
}
@ Override
void getarea() {
		System.out.println("Enter the length:");
		int len = sc.nextInt();
		System.out.println("Enter the width :");
		int width = sc.nextInt();
		System.out.println("area : " +len * width);
	}
}

