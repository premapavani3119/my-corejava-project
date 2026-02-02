package com.javaintro;

public class Test {
	{
	System.out.println("block");
}

	static {
		System.out.println("static block");
		Test t1 = new Test();
	}
	
	{
		System.out.println("instance block");
		//Test t1 = new Test();
	}
	public static void main(String[] args) {
		System.out.println("main method block");
		Test t = new Test();
		Test t1 = new Test();
	}
		
		}
		


