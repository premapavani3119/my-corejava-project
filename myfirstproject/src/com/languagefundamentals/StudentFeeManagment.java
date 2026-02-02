package com.languagefundamentals;

import java.util.Scanner;

public class StudentFeeManagment {
	Scanner sc = new Scanner(System.in);

	int rollno;
	String name;
	String course;
	double Totalfee;
	double Feepaid;
	double pendingfee;

	void studentdeatails() {
		System.out.println("Enter the rollno:" );
		rollno = sc.nextInt();
		System.out.println("Enter the name:" );
		name = sc.next();
		System.out.println("Enter the course:");
		course = sc.next();
		System.out.println("Enter the Totalfee:");
		Totalfee = sc.nextInt();
		System.out.println("Enter pay amount:" );
		Feepaid = sc.nextInt();
	}

	void calpendingfee() {
		pendingfee = Totalfee - Feepaid;

	}

	void showdeatails() {
		System.out.println("Student Rollno:" + rollno);
		System.out.println("Student Name:" + name);
		System.out.println("Student course:" + course);
		System.out.println("Student Total coursefee:" + Totalfee);
		System.out.println("Student payable amount:" + Feepaid);
		System.out.println("Pending fee amount: " + pendingfee);
	}

	public static void main(String[] args) {
		StudentFeeManagment o = new StudentFeeManagment();
		o.studentdeatails();
		o.calpendingfee();
		o.showdeatails();
	}

}
