package com.languagefundamentals;

import java.util.Scanner;

public class Elecricitybill {
	Scanner sc = new Scanner(System.in);
	String consumername;
	int unitsconsumed;
	double rate_perunit;
	double extrabill;

	
	double calculatebill() {
		double TB = unitsconsumed * rate_perunit;
		double finalbill = TB;

		if (unitsconsumed > 500) {
			double extrabill = TB * 5 / 100;
			finalbill = TB + extrabill;

		}
		return finalbill;
	}
	void show() {
		System.out.println("enter the consumername: " +consumername);
		System.out.println("enter the unitsconsumed: " +unitsconsumed);
		System.out.println("enter the rate per unit:" + rate_perunit);
		System.out.println("Total Bill Amount :" + calculatebill());
		System.out.println("**********************");
		
	}

	public static void main(String[] args) {
		Elecricitybill obj = new Elecricitybill();
		//int  obj= obj.calculatebill();
		obj.consumername = "pavani";
		obj.unitsconsumed= 800;
		obj.rate_perunit = 10;
		obj.show();
		
		
		
	}
}
