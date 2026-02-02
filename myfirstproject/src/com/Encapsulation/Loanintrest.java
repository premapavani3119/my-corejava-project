package com.Encapsulation;
/*Create a Loan class with:

loanAmount and interestRate as private variables

Interest rate should be allowed only between 5% and 15%

Display error message if rate is outside the range

Expected Output (Valid Input):

Loan Amount: 500000
Interest Rate: 10%*/

public class Loanintrest {
	private String name;
	private double loanamount;
	private double intrest;
	private int no_ofdays;
	private double  rateof_intrest;
	
	/*public Loanintrest(String name, double loanamount,double intrest_rate, int no_ofdays) {
		super();
		this.name = name;
		this.loanamount = loanamount;
		this.intrest = intrest;
		this.no_ofdays = no_ofdays;
		this.intrest_rate = rateof_intrest;
	}*/

	public int getNo_ofdays() {
		return no_ofdays;
	}

	public void setNo_ofdays(int no_ofdays) {
		this.no_ofdays = no_ofdays;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getLoanamount() {
		return loanamount;
	}

	public void setLoanamount(double loanamount) {
		this.loanamount = loanamount;
	}


	public double getintrest() {
		return intrest;
	}

	public void setintrest(int rateof_intrest) {
		 this.rateof_intrest = rateof_intrest;
	}

	double calculateintrest() {
		if(rateof_intrest>=5 && rateof_intrest<= 15 && loanamount >=100000 && loanamount <=500000 ) {
			double no_ofyears = no_ofdays/365.0;
	   return  intrest =  (loanamount * no_ofyears * rateof_intrest)/100;
		}else {
			System.out.println("invalid loan amount and intrest rate");
			return 0;
		}
	}
	double totalamount() {
		double totalamount= loanamount + intrest;
		return totalamount;
	}
	
	/*void display() {
		System.out.println("person name: " + getName());
	System.out.println("loan Amount: " + getLoanamount());
	System.out.println("Intrest Amount : " +calculateintrest());
	System.out.println("After intrest payable Amount: " + totalamount());
	}*/
	public static void main(String[] args) {
		//pass the values using constractors
		//Loanintrest  l1 = new Loanintrest("pavani",400000,12,365);
		Loanintrest  l1 = new Loanintrest();
		//l1.display();
		//pass(or)set the values using setters
		l1.setName("pavan");
		l1.setLoanamount(400000);
		l1.setintrest(12);
		l1.setNo_ofdays(365);
		
		// display the results using getters
		System.out.println("person name: " +l1.getName());
		System.out.println("loan Amount: " + l1.getLoanamount());
		System.out.println("Intrest Amount : " +l1.calculateintrest());
		System.out.println("After intrest payable Amount: " + l1.totalamount());
		// we pass (or) set values both using constructors or using setters and getters.
		
		}
	}
