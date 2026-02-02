package com.languagefundamentals;
//find gross,netsalary 
//gross salary means  original salary before deductions
// net salary means salary after deductions.

// find netsalary,grosssalaty
//cgst =10;
//pf = 7
//dailyA= 8;

public class Employee {
	 String empName;
	 int basicsalary = 10000;
	 int yearlybasicsal;
	 double cgst;
	 double Pf;
	 double DA;
	 double  Netsalary;
	  double yearlynetsalary;
	 static {
		 System.out.println("Employee  Salary Deatails: ");
	 }
	 void empdeatails()
	 {
		 cgst= (basicsalary * 0.10);
		  Pf= (basicsalary * 0.07);
		  DA = (basicsalary * 0.08);
		  Netsalary =basicsalary - cgst - Pf + DA;
		  yearlybasicsal= basicsalary * 12;
		  yearlynetsalary = Netsalary * 12;
		  }
	 
	 void printdeatails() {
		 System.out.println("monthly gross salry of a employee: " + basicsalary);
		 System.out.println("yearly gross salry of a employee: " + yearlybasicsal);
		 System.out.println("Monthly netsalary  after deduction: " + Netsalary);
		 System.out.println("yearly netsalary of a emploee: " +   yearlynetsalary);
	 }
	 public static void main(String[] args) {
		 Employee o = new Employee();
		 o.empName = "pavani";
		 o.empdeatails();
		 o.printdeatails();
		 
		 
		 
		
	}

}
