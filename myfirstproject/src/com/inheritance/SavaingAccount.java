package com.inheritance;

public class SavaingAccount {
static class SavingsAccount extends BankAccount {
	public SavingsAccount(String AHoderName, double depositamount) {
		super(AHoderName, depositamount);}
@Override
	double withdraw(double withdrawamount) {
			if (totalbalance - withdrawamount>= 1000) {
				totalbalance =  totalbalance - withdrawamount;
				}
			else {
				System.out.println("Withdral is denid");
			}
				return totalbalance;
			}
	}
public static void main(String[] args) {
		 SavingsAccount o = new  SavingsAccount("pd",20000);
		 o.deposit(10000);
		//o.display();
		 o.withdraw(5000);
		 
		 
		 o.display();
		 
		 
		 }
}



