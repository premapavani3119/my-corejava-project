package com.languagefundamentals;

public class Bankcopyconstructor {
	long accountnum;
	String holdername;
	int balance;
	Bankcopyconstructor(){
		
	}

	public Bankcopyconstructor(long accountnum,String holdername,int balance) {
		this.accountnum = accountnum;
		this.holdername= holdername;
		this.balance= balance;
		//System.out.println("balance before updating: "+ balance);
		}
	//copy constructor
	Bankcopyconstructor(Bankcopyconstructor b){
		this.accountnum = b.accountnum;
		this.holdername = b.holdername;
		this.balance = b.balance = 500;
	}
	void show() {
		System.out.println("account number: "+ accountnum);
		System.out.println("holdername : "+ holdername);
		System.out.println("balance  after update:"+ balance);
	}
	
//after  version 25 not mandatory public static void main  in main method....
	void main() {
		Bankcopyconstructor  o = new Bankcopyconstructor(123445667,"pavani",10000);
		System.out.println("original data");
		o.show();
		Bankcopyconstructor o1 = new Bankcopyconstructor(o);
		System.out.println(" after update");
		//new Bankcopyconstructor();
		o1.show();
	}

}
