package com.logicalstatements_if_else;
//case statements are used to check multible statements at a time..
//here we check 3,4,5  cases at a time ..

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		System.out.println("main method started!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a day!!");
		int  day =  sc.nextInt();
		System.out.println("Day discription : " + getDayDescription(day));
	}
	static String getDayDescription(int day) {
		return switch(day) {
		case 1 ->"sundays are always holidays!!";
		case 2 -> " monday always lazy day";
		case 3,4,5->"tue,wed,thursday are boaring days";
		
		case 6->"friday always funday";
		case 7->"saturday is always happy day";
		default -> "not valid day";
		};
		
	}
}

		

