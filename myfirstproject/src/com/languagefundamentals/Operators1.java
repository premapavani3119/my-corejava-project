package com.languagefundamentals;
//Ternary operator --->?  :
//syntax: variable = (condition)? value_if_true : value_if_false

public class Operators1 {

	public static void main(String[] args) {
		int marks = 90;
		String result = (marks>90)? "grade A"
				:(marks>85)? "grade B"
				:(marks>70)? "grade c "
				:"fail";	
		System.out.println(result);
		
		int num =20;
		String even = ((num % 2 == 0)?"a is even":"a is odd");
		System.out.println("even");
		
		int age = 20;
		String vote = ((age > 18) ? "eligibleforvote" : "noteligibleforvote");
		System.out.println(vote);
		int a = 10;
		int b = 20;
		int c = 100;
		int max = (a > b) ? (a > c) ? a : c : (b > c) ? b : c;
		System.out.println("The max value is :" + max);
		int a1 = 10;
		int b1 = 20;
		int c1 = 30;
		int d1 = 50;
		int m = (a1 > b1) ? ((a1 > c1) ? ((a1 > d1) ? a1 : d1) : ((c1 > d1) ? c1 : d1))
				: ((b1 > c1) ? ((b1 > d1) ? b1 : d1) : ((c1 > d1) ? c1 : d1));
		System.out.println("The value of m:" + m);
	}
}
