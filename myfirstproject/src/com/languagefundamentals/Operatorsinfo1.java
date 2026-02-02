package com.languagefundamentals;

public class Operatorsinfo1 {
	public static void main(String[] args) {
		int a = 5;
		int b = 10;
		System.out.println("Unary operators:");
		System.out.println(--a + a++ + ++a + --a + a++ + ++a);
		System.out.println( "value of a a:" + a);
		System.out.println(++b + ++a +a + a++ - a++ - ++b);
		System.out.println("value of a is  : " + a);
		System.out.println("valus of b is : " + b);
		
		System.out.println( a++ + ++a + --a + a++ + a--);
		System.out.println("value of a :"  + a);
		System.out.println("bitwise operators: ");
		System.out.println(96 &39);
		System.out.println(27 & 67);
		System.out.println(96 |39);
		
		

	}

}
