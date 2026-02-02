package com.languagefundamentals;
/*area of square  = side * side
area of triangle = 1/2 * base * height;
area of circle  = pi * radius * radius
area of rectangle = length * height*/

// with return type and with arguments

import java.util.Scanner;

public class Methods5 {
	double areaofcircle(double r) {
		double area = Math.PI * r * r;
		return area;

	}

	int square(int s1, int s2) {
		int areaofsquare = s1 * s2;
		return areaofsquare;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Methods5 o = new Methods5();

		System.out.println("enter the  radius: ");
		int r = sc.nextInt();
		//o.areaofcircle(r);
		double result = o.areaofcircle(r);
		System.out.println("radius of circle is:" + result);

		System.out.println("enter the side1: ");
		int s1 = sc.nextInt();
		System.out.println("Entrr the side2: ");
		int s2 = sc.nextInt();
		//o.square(s1, s2);
		int squareresult = o.square(s1, s2);
		System.out.println("area of sqaure is : " + squareresult);
		sc.close();
	}

}
