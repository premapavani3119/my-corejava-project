package com.languagefundamentals;

public class Datatypes1 {
	void convertion() {
		
		byte b = -124;
		int i = 130;
		byte b1 = (byte) i;  // into  to byte
double  n = 100.13456789;
float d = (float) n; 
char  c = 'A';
int c1 = c;
char  c2 ='a';
int c3 = c2;
String s = "123";
int num  = 12;
String str = String.valueOf(num);

System.out.println(str);
System.out.println(Integer.parseInt(s));

float f1 = 10.1234567889F;        //double to float
double double1 = (double) f1;
System.out.println("The value of c1 : " +c1);
System.out.println("The value of c3 : " +c3);



System.out.println("The value of f1 : " + f1);	
System.out.println("The value of double " + double1);
System.out.println("The value of b1: " + b1);
System.out.println("The value of i :" +i);
System.out.println("the value of byte :" +b);
		System.out.println("The value of double : " + n);
		System.out.println("The value of n float is : " + d);
		System.out.printf("The value of  float in 2 decimal only: %.2f:",+ d);

	}

	public static void main(String[] args) {
		Datatypes1 o = new Datatypes1();
		o.convertion();

	}

}
