package com.languagefundamentals;
//byte --> short--> int--> long--> float--> double-->

public class Methods1 {
	 static int  x = 100;
	static  int   y = 2;
	//no return type + no arguments
	void add() {
		int  a= 10;
		int b = 20;
		System.out.println("sum of numbers: " + (a + b));
	}
		void sub() {
			int x= 20;
			double y = 10;
		System.out.println("subtraction of two numbers: " + (x -y));
		}
		
		void mul() {
			long  a = 12;
			double b = 122334;
			System.out.println("multiplication of two numbers: "+  a * b);
		}
		
		// no return type + with arguments
		void div(long a, long b) {
			System.out.println(" div of numbers: " + a / b);
		}
		void mod(int a, int b) {
			//int x = 100;
			//int y = 2;
			System.out.println("modlus of numbers: " + a % b);
		}

	  public static void main(String[] args) {
		  Methods1 o = new Methods1();
//		  calling method without values
		 o.add();
		 o.sub();
		 o.mul();
		 o.div(50,2);
//		 call by value (it takes values declared on the top ) 
		 o.mod(x,y);
		 
		
	}

}
