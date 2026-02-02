package com.javaintro;

public class Check1 {
	public static void Staticmethod() {
		System.out.println("it is a static method");
		Check1 obj1 = new Check1();
		//obj1.instancemethod();
	}//instance method
	public void instancemethod() {
		System.out.println("it is the insance method");
		//Staticmethod();
	}

	public static void main(String[] args) {
		Check1 obj1 = new Check1();
		Staticmethod();
		obj1.instancemethod();
		
	}

}
