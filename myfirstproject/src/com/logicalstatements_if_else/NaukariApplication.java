package com.logicalstatements_if_else;

import java.util.Scanner;

public class NaukariApplication {
	static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {
int percentage;
	System.out.println("Welcome To Nauki Application!! ");
	System.out.println("Enter  FirstName:");
	String FN  = sc.nextLine();
	System.out.println("Enter  LastName:");
	String LN  = sc.next();
	System.out.println("Enter your qualication check: ");
	String qualification = sc.next();
	if(qualification.equalsIgnoreCase("B.tech")){
		System.out.println("B.tech graduats eligible!!");
		System.out.println("Enter your percentage");
		percentage = sc.nextInt();
		if(percentage >60 && percentage<100) {
		System.out.println("your percentage Matched..Eligible for this Role ");
		System.out.println("Enter your Experience");
		int exp = sc.nextInt();
		if(exp>=0 && exp<=3 ) {
			System.out.println("Person eligible for this Role");
			System.out.println("Enter your Skills:Java/ Python/.Net/Sql/HTML/CSS");
			String skill = sc.next();
			if(skill.equalsIgnoreCase("java") || 
					skill.equalsIgnoreCase("python") ||
					skill.equalsIgnoreCase("java") ||
					skill.equalsIgnoreCase("sql") ||
					skill.equalsIgnoreCase(".Net")) {
			System.out.println("Eligible for Backend  Roles...");
			System.out.println("You appication succesfully submited!!");
			}else {
				System.out.println("Eligible for Frontend Roles");
			}
				}else {
					System.out.println("we want only 0-3 exp candidates");
				}
			}else {
				System.out.println("Your percentage is lessthan 60");
				}
	}else{
		System.out.println("This job Role only for B.tech Graduates..");
		}
	}
}
