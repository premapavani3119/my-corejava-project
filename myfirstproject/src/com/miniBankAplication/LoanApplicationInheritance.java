package com.miniBankAplication;

import java.util.Scanner;
import java.util.regex.Pattern;
// check existing loans
//loan amount limit
//past loan payment history

public class LoanApplicationInheritance {
	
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
int checksalary() {
	System.out.println("Enter salary");
	int sal = sc.nextInt();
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
boolean loanHistory(){
	return true;
}
int loanlimit() {
	System.out.println("Enter Amount:");
	int loanamount = sc.nextInt();
	return loanamount;
}
double getROI() {
	return 5.5;
}
	public static void main(String[] args){
		System.out.println("Welcome To the Pavani's loan Aplication");
		LoanApplicationInheritance p1= new LoanApplicationInheritance();
		if(p1.validateAadhaar()&& p1.validatePan() && p1.validateMobile()) {
			int sal = p1.checksalary();
			int age = p1.checkAge();
			long  cibils =p1.checkcibilScore();
			int loanamount= p1.loanlimit();
			 int exp =p1.checkExperience();
			if(sal>10000 && age>22 && cibils>750 && loanamount<=5000 &&  exp >2 && p1.loanHistory()) {
				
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
	
		


	
		

