package com.inheritance;
/*Write a Java program to create a class known as "BankAccount" with
 *  methods called deposit() and withdraw(). 
 *  Create a subclass called SavingsAccount that overrides the withdraw() method to prevent withdrawals 
 *  if the account balance falls below one hundred.*/

public class BankAccount {
	String AHolderName;
	double depositamount;
	double initialamount;
	double totalbalance;
	double withdrawamount;

	public BankAccount(String AHolderName, double initialbalance) {
		super();
		this.AHolderName = AHolderName;  
		this.totalbalance = initialbalance;
	    this.initialamount = initialbalance;
	   // double withdrawamount=initialbalance;
		}
BankAccount() {}
double deposit(double depositamount) {
		totalbalance = totalbalance+ depositamount;
		return totalbalance;
		}
double withdraw(double withdrawamount) {
			totalbalance =  totalbalance - withdrawamount;
			return totalbalance;
	}

void display() {
	 System.out.println("AccountHoder Name: "+AHolderName);
	 System.out.println("initial: "+initialamount);
	System.out.println("after deposit: "+ totalbalance);
	 System.out.println("After withdraw : "+totalbalance);
	 
}
}
