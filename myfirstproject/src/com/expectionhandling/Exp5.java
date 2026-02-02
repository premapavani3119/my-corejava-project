package com.expectionhandling;

public class Exp5 {
	void method1() {
		System.out.println("method1 started");
		try {
		method2();
		}
		finally {
			System.out.println(" finally block");
		}
		
	}void method2(){
		System.out.println("method2 started");
		try{
		method3();
		}
		finally {
			System.out.println(" finally block");
		}
	}
void method3(){
	System.out.println("method3 started");
		try{
			int a=10;
			int b =0;
			System.out.println(a/b);
			}
		finally {
			System.out.println("method3 finally block");
		}
}
		
public static void main(String[] args) {
	Exp5 e1 = new Exp5();
	try {
		e1.method1();
	}catch(Exception e) {
		System.out.println("exception handled in main");
	}
	
		
	}

}
