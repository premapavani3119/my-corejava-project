package com.languagefundamentals;

public class Varaibles {
	//primitive + int type 

		static int n2= 19;
		//primitive  + object 
		String str = "pavani";
		static int n1 = 123;// static variable
		//here we getting error we cannot use both static and instance varaibles in same class with same varaible name
		//Duplicate field Price.n1
		void m1() {
			 int n1 = 120;
			 System.out.println("instance varaible of n1: " + n1);
		}
		

		
	public static void main(String args[]){
		
		System.out.println("Main method stated!!");
		Varaibles o  = new Varaibles();
		o.m1();
		
		Varaibles o2 = new Varaibles();
		System.out.println(o.str);
		int n1 = 3119;//local varaible 
		
		System.out.println(o.n2);
		//System.out.println(n);
		System.out.println(Varaibles.n2);
		//System.out.println(str);
		System.out.println(o2.n1);
		System.out.println(o.n1);
		System.out.println(n1);
		System.out.println("************");
		System.out.println("The value of static variable n1: "+ Varaibles.n1);
		//System.out.println("value of instance varaible n1: "+this.n1);
		System.out.println("value of local varaible n1:" + n1);
		o.m1();
	


	
	
	}

}
