package com.languagefundamentals;

public class Emp2 {
Integer  Basicsalary= 5000;
	Integer bonus = 10; //wrapper Integer class
	Integer annual_salary;
	Double annual_bonus;//Wrapper Double class
	Double Total_earnings;
	
	void deatails(){
		annual_salary =Basicsalary* 12;
		System.out.println("Annual salary of person: "+ annual_salary);
		
		annual_bonus = (Basicsalary * 0.01);
		System.out.println("Annual Bonus of person: " + annual_bonus);
		
		Total_earnings = annual_salary * annual_bonus;
		System.out.println("Emp total earnings: " +Total_earnings);
		
		
		
	}

	// in java 25....no need to create obj for instance methods also
	 void main() {
		Emp2 obj = new Emp2();
		deatails();
	}

}
