package com.languagefundamentals;
public class HomeLoan {
		 String borrowarname;
		 double LoanAmount;
		 int  years; // for year we can also keep double but can't convert double to int
		// double  rate;
		 double totalrepay;
		 static {
			 System.out.println("Home Loan  Department Activatted");	 
		}
		 
		 //another way of calculating totalrepayAmount
		// void calculateRepayment() {
		//double  intrest = (LoanAmount * rate * years) / 100 ; 
		//totalrepay = LoanAmount + intrest;
		 
		 //simple intrest(SI) = pricipal*rate of intrest *time
		 void calculateRepayment() {
		 totalrepay = LoanAmount + (0.08 * LoanAmount * years);
		 }
		 
		 void showdeatails() {
			 System.out.println("barrowardeatails");
			 System.out.println("Name of the  Barrowar: " + borrowarname);
			 System.out.println("LoanAmount: " + LoanAmount);
			 System.out.println("No.of years for the Loan: " + years);
			 System.out.println("Total RepayAmount : " + totalrepay);
			 }
		 public static void main(String[] args) {
			 HomeLoan o = new HomeLoan();
			 o.borrowarname ="pavani";
			 o.LoanAmount = 5000;
			 o.years = 10;
			 o.calculateRepayment();
			 o.showdeatails();
			 
			 HomeLoan o1 = new HomeLoan();
			 o1.borrowarname ="megha";
			 o1.LoanAmount = 10000;
			 o1.years = 20;
			 o1.calculateRepayment();
			 o1.showdeatails();
		 }
}

