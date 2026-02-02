package com.languagefundamentals;

import java.util.Scanner;

public class Methods6 {
	static Scanner sc = new Scanner(System.in);
	static String Branchname = "Bethamcherla";
	static String IFSCCODE = "HDFC2001BTC";
	static int savingsamount = 2000;

	static String getaccountnumber() {
		System.out.println("Enter account number : ");
		String ano = sc.next();
		return ano;
	}

	static String getaccountname() {

		System.out.println("Enter the name : ");
		String aname = sc.next();
		return aname;
	}

	static double getdepositamount() {
		System.out.println("Enter deposit amount: ");
		int amount = sc.nextInt();
		return amount;
	}

	static double savings() {
		return 2000;
	}

	static double caltamount(double deposit, double savings) {
		return deposit + savings;
	}

	public static void main(String[] args) {
		Methods6 m1 = new Methods6();
		System.out.println("*******Account Holder Deatails*******");
		String ano = getaccountnumber();
		String aname = getaccountname();
		double deposit = getdepositamount();
		double savingsamount = savings();
		double TotalAmount = caltamount(deposit, savingsamount);

		System.out.println("Account number is : " + ano);
		System.out.println("Account Holder name : " + aname);
		System.out.println("branch :" + Branchname);
		System.out.println("IFSC Code: " + IFSCCODE);
		System.out.println("fixed savingsamount:" + savingsamount);
		System.out.println("Total Amount is : " + TotalAmount);

		//another way with no retun type + no arguments.
		/*
		 * int da = m1.getdepositamount();
		 * 
		 * System.out.println("Deposit amount is : " + da);
		 * System.out.println(savingsamount);
		 * System.out.println("Total Amount in the bank is : " + (da + savingsamount));
		 */

	}

}
