package com.Applications;

import java.util.Scanner;
import java.util.regex.Pattern;
// check existing loans
//loan amount limit
//past loan payment history

public class LoanApplicationInheritance {
	boolean ishistory;
	static Scanner sc = new Scanner(System.in);
	boolean validateAadhaar() {
	        System.out.print("Enter Aadhaar Number: ");
	        String aadhaar = sc.next();
	        
	        String aadharRegex = "^[2-9]{1}[0-9]{11}$";
	        return Pattern.matches(aadharRegex, aadhaar);
	  }
	boolean validatePan() {
	System.out.println("Enter Pan number");
	String  pan = sc.next();
	
	String panRegex = "^[A-Z]{5}[0-9]{4}[A-Z]$";
	return Pattern.matches(panRegex, pan);
	
}
boolean validateMobile() {
        System.out.print("Enter Mobile Number: ");
        String mobile = sc.next();
        
         String mobileRegex = "^[6-9]{1}[0-9]{9}$";
       return Pattern.matches(mobileRegex, mobile);
       }
double  checkmonthlysalary() {
	System.out.println("Enter Monthly salary");
	double sal = sc.nextDouble();
	return sal;
}

int checkAge() {
	System.out.println("Enter Age:");
	int age = sc.nextInt();
	return age;
}
long checkcibilScore() {
		System.out.println("Enter CIBIL score:");
		int cibilscore  = sc.nextInt();
		return cibilscore;
}
	
int checkExperience() {
		System.out.println("Enter your Experience:");
		int exp = sc.nextInt();
		return exp;
}
boolean loanHistory() {
    System.out.print("Any previous loan default? (true/false) : ");
    boolean hasDefault = sc.nextBoolean();
    return !hasDefault; 
}

int loanamount() {
	System.out.println("Enter Loan Amount:");
	int loanamount = sc.nextInt();
	return loanamount;
}
 int tenuremonths() {
	 System.out.println("Enter Payble TenureMonths: ");
	 int tenuremonths = sc.nextInt();
	 return tenuremonths;
 }

 boolean validateEMI(double loanAmount, int tenureMonths, double annualROI, double monthlyIncome) {

	    double years = tenureMonths / 12.0;

	    double totalInterest = loanAmount * annualROI * years / 100;

	    double totalAmount = loanAmount + totalInterest;

	    double emi = totalAmount / tenureMonths;

	    double maxAllowedEmi = monthlyIncome * 0.40;

	    return emi <= maxAllowedEmi;
	}


double getROI() {
	return 5.5;
}
	public static void main(String[] args){
		System.out.println("Welcome To the Pavani's loan Aplication");
		LoanApplicationInheritance p1= new LoanApplicationInheritance();
		if(p1.validateAadhaar()&& p1.validatePan() && p1.validateMobile()) {
			double sal = p1.checkmonthlysalary();
			int age = p1.checkAge();
			long  cibils =p1.checkcibilScore();
			int loanamount= p1.loanamount();
			 int exp =p1.checkExperience();
			 int tenure = p1.tenuremonths();
				
			if(sal>100000 && age>22 && cibils>750 && loanamount<=800000 &&  exp >2 && p1.loanHistory()&&p1.validateEMI(loanamount, tenure, p1.getROI(), sal)) {

				
				System.out.println("Congratulations your Loan Is Approved");
				System.out.println("With LoanOfIntrest:  "+ p1.getROI() );
			}
			else {
				System.out.println("your Loan is Rejected");
			}
		}
			else {
				System.out.println("Invalid Profile please provid valid deatails");
			}
		}
	}
	
		


	
		

