package com.languagefundamentals;

public class Datatypes {
	byte b = 10;
	short s= 1237;
	int i = 1234;
	float f = (float) 1234;
	long L = 0L;
	long l2 = 1235489L;
	long l3 = 2147836489878988654l;
	
	float f1  = 2.0123456789f;
	float f2 = 100;
	double d1 = 1.234567890;
	double d2 = 1.2345677880234d;
	double d3 = 1.234567;
	char c1 =  'p';
	char c2 = '\u0040';
	char c3 = 65535;
	boolean b1 = true;
	
	
	public static void main(String[] args) {
		System.out.println("main method stated!!");
		Datatypes d1 = new Datatypes();
		System.out.println(d1.b);
		System.out.println(d1.s);
		System.out.println(d1.i);
		System.out.println(d1.f);
		System.out.println(d1.l2);
		System.out.println(d1.l3);
	
		System.out.println(d1.f1);
	
		System.out.println(d1.f2);
		System.out.println(d1.d1);
		System.out.println(d1.d2);
		System.out.println(d1.d3);
		System.out.printf("%.2f\n", d1.f1);
	
		System.out.println(d1.c1);
		System.out.println(d1.c2);
		System.out.println(d1.c3);
		System.out.println(d1.b1);
		//System.out.println(d1.b);
	
	}
	
	
	
		

}
