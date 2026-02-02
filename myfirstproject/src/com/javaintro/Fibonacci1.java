package com.javaintro;

public class Fibonacci1 {

	public static void main(String[] args) {
		int a = 0 , b= 1, n =10;
		for ( int  i = 2; i<n; i++)
		{
			int c = a + b;
			System.out.println(" " + c);
			a = b ;
			b = c;
			}
		
	
	}

}
