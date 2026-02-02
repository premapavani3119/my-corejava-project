package com.logicalstatements_if_else;

import java.util.Scanner;

public class MatromanyAplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to the pavani's Matromany!! ");
		System.out.println("Enter your FullName: ");
		String name = sc.next();
		System.out.println("Enter your  age ");
		int age = sc.nextInt();
		if (age >= 23 && age <= 27) {
			System.out.println(" Age is matched.. lets move forward!!");
			System.out.println("Enter your Assets & salary");
			System.out.println("Enter your Assets..");
			double Assets = sc.nextDouble();

			if (Assets >= 100000 && Assets < 1000000) {
				System.out.println("wow lets continue disscustion!!");
				System.out.println("Enter your salary");
				float sal = sc.nextFloat();
				if (sal > 50000.0 && sal <10000000.0) {
					System.out.println("good to know .... good salary");
					System.out.println("Enter your height!!");
						float height = sc.nextFloat();
						if (height > 5.2 && height < 6.5) {
							System.out.println("our height is matched!! good look");
							System.out.println("Enter your wight also....");
							double weight = sc.nextDouble();
							if (weight > 45 & weight < 75) {
								System.out.println("wow looks so beautiful ");
								System.out.println("Enter how much dowry yoe expectd...");
								int dowry = sc.nextInt();
								if (dowry >=1000000 && dowry<=2000000) {
									System.out.println("we are ok... this much doery!! lets procced");
								System.out.println("All are ok lets get engaged soon....");
								System.out.println("Thank you for  visiting our matromany site1!!");
							} else {
								System.out.println("your Expectations are too much!!");
								System.out.println("your not met my Requirments!!!!");

							}
						} else {
							System.out.println("your weight too much....");
						}

					} else {
						System.out.println("your height is not matched...");
					}
				} else {
					System.out.println("your salary too low sorry to say!!");
				}
			} else {
				System.out.println("your assets are not good!!");
			}

		} else {
			System.out.println("our age is not matched!!");
		}
		sc.close();
	}
}
