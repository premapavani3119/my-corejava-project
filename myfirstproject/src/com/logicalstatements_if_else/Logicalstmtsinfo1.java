package com.logicalstatements_if_else;

import java.util.Scanner;

public class Logicalstmtsinfo1 {
	Scanner sc = new Scanner(System.in);
	// WAP find sum and avg  marks based on the avg decide grades
		void Grades() {
		System.out.println("Enter the n1: ");
		int n1 = sc.nextInt();
		System.out.println("Enter the n2: ");
		int n2 = sc.nextInt();
		System.out.println("Enter the n3: ");
		int n3 = sc.nextInt();
		int sum = n1+ n2+ n3;
		int avg = sum/3;
		System.out.println("avg is: " + avg);
		if(avg >=90 && avg <=100) {
			System.out.println("gradeA");
		}
		else if(avg >=80 && avg <=90) {
			System.out.println("gradeB");
		}
		else if(avg >=70 && avg <=80) {
			System.out.println("gradec");
			}
		else if(avg >=60 && avg <=70) {
			System.out.println("graded");
		}
		else if(avg >=50 && avg <=60) {
			System.out.println("gradeE");
		}
		else if(avg >=40 && avg <=50) {
			System.out.println("The student just psssed...");
		}else {
			System.out.println("Failed");
		}
		}
//check positive or negative
	void positivenumber() {
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		if (n > 0) {
			System.out.println("The given number is pisitive");
		} else {
			System.out.println("The given number is negitive");

		}
	}

	void Even() {
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		if (num % 2 == 0) {
			System.out.println("The given number is even");

		} else {
			System.out.println("The given number is odd");
		}
	}
//check A number is divisible by 5 & 11
	void Check() {
		System.out.println("Enter the number:");
		int num1 = sc.nextInt();
		if (num1 % 5 == 0 && num1 % 11 == 0) {
			System.out.println("The given number is  divisible of both 5 & 11");
		} else {
			System.out.println("The given number is  not divisible of both 5 & 11");
		}
	}
// check given char is uppercase or lowercase
void Upper() {
		System.out.println("Enter the character:");
		int ch = sc.next().charAt(0);
		if (ch >= 'A' && ch <= 'Z') {
			System.out.println("The given number is in Uppercase");
		} else {
			System.out.println("The given number is not in uppercase");
		}
	}

	void Lower() {
		System.out.println("Enter the character:");
		int ch1 = sc.next().charAt(0);
		if (ch1 >= 'a' && ch1 <= 'z') {
			System.out.println("The given number is in Lowercase");
		} else {
			System.out.println("The given number is not in Lowercase");
		}
	}
// to check vowel or not
	void Vowel() {
		System.out.println("Enter the character:");
		int ch2 = sc.next().charAt(0);
		if (ch2 == 'a' || ch2 == 'e' || ch2 == 'i' | ch2 == 'o' | ch2 == 'u' || ch2 == 'A' || ch2 == 'E'
				|| ch2 == 'I' | ch2 == 'O' | ch2 == 'U') {
			System.out.println("The given number is vowel");
		} else {
			System.out.println("The given number is  not vowel");
		}
	}

	/*
	 * "Good Morning" (5–11) "Good Afternoon" (12–16) "Good Evening" (17–20)
	 * "Good Night" (21–24)
	 */
	void Time() {
		System.out.println("Enter the Time:");
		int t = sc.nextInt();
		if (t >= 5 & t <= 11) {
			System.out.println("GoodMorning...");
		} else if (t >= 12 && t <= 16) {
			System.out.println("GoodAfternoon:");
		} else if (t >= 17 && t <= 20) {
			System.out.println("GoodEvining:");
		} else {
			System.out.println("Goodnight.....");
		}
	}

public static void main(String[] args) {
		Logicalstmtsinfo1 obj = new Logicalstmtsinfo1();
		obj.Grades();
		obj.positivenumber();
		obj.Even();
		obj.Check();
		obj.Upper();
		obj.Lower();
		obj.Vowel();
		obj.Time();
		obj.Grades();
		

	}

}
