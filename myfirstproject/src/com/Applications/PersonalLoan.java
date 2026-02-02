package com.Applications;

import java.util.Scanner;

public class PersonalLoan extends LoanApplicationInheritance {
	static Scanner sc = new Scanner(System.in);

	String customername() {
		System.out.println("Enter customerName: ");
		String cname = sc.next();
		return cname;
	}
	String Adressdetails() {
		String address = "";
		System.out.println("Enter the  street name: ");
		String sname = sc.next();
		System.out.println("Enter the  street number: ");
		int snumber = sc.nextInt();
		System.out.println("Enter the float number: ");
		int floatnumber = sc.nextInt();
		System.out.println("Enter the city name: ");
		String city = sc.next();
		System.out.println("Enter the  state: ");
		String state = sc.next();
		return address;
	}

	boolean ismarriedstatus() {
		System.out.println("Are you Marrid:  (yes/no)");
		boolean status = true;
		return !status;
	}

	double checkLoanamount() {
		System.out.println("Enter loanAmount: ");
		double lamount = sc.nextDouble();
		return lamount;
	}

	double getROI() {
		return 10.5;
	}

	public static void main(String[] args) {
		System.out.println("Welcome To the Personal LoanBanking!! ");
		LoanApplicationInheritance p1 = new LoanApplicationInheritance();
		PersonalLoan p2 = new PersonalLoan();
		String cname =p2.customername();
		if (p2.validateAadhaar() && p2.validatePan() && p2.validateMobile()) {
			 double sal = p2.checkmonthlysalary();
			int age = p2.checkAge();
			long cibils = p2.checkcibilScore();
			int loanamount = p2.loanamount();
			boolean status =p2. ismarriedstatus();
			//int exp = p1.checkExperience();
			if (sal > 50000.00 && age > 18 && cibils > 700 && loanamount <= 500000 && p2.loanHistory()) {

				System.out.println("Congratulations your Personal Loan Is Approved");
				System.out.println("With LoanOfIntrest:  " + p2.getROI());
			} else {
				System.out.println("your Loan is Rejected");
			}
		} else {
			System.out.println("Invalid Profile please provid valid deatails");
		}
	}

}
