package com.languagefundamentals;
// here apan card is both collection of numeric+ alphabets.
// even though we enter the numbers it considers sequence of charactars, then does't thows an error.


import java.util.Scanner;

public class Methods3 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the person name: ");
	String str =sc.next();
	
	
	System.out.println(" Enter the phone number: ");
	long PN = sc.nextLong();
	
	System.out.println("Enter the Adharno : ");
	long AN = sc. nextLong();
	
	System.out.println("Enter the Height: ");
	double h = sc.nextDouble();
	
	System.out.println("Enter the weight: ");
	float f = sc.nextFloat();
	
	System.out.println("Enter the maretial status:");
	boolean b = sc.nextBoolean();
	
	System.out.println("Enter gender:");
	char c = sc.next().charAt(0);
	
	System.out.println("Enter the PAN number is :");
	String  s = sc.next();
	
	//creating an object
	Methods3 o = new Methods3();
	//calling method by value  with reference varaible
	o.getname(str);
	o.getpn(PN);
	o.getAN(AN);
	o.getpan(s);
	o.getheight(h);
	o.getweight(f);
	o.getmaretialstatus(b);
	o.getgender(c);
}
	
	void getname(String str) {
		System.out.println("Name of the person is:"+str);
		
	}
	void getpn(long PN) {
		System.out.println("person phone number is : "  + PN);
		
	}
	void getAN( long AN) {
		System.out.println("Adhar number of person is: " + AN);
	}
	void getpan(String s) {
		System.out.println("person PAN number is: "+s);
		
	}
	void getheight( double h) {
		System.out.println("Height of the person is: " + h);
		}
	void getweight(float f) {
		System.out.println("Weight of the person is: "+ f);
	}
	void getmaretialstatus(boolean b) {
		System.out.println("Maretial status of person is : "+ b);
		}
	void getgender(char c) {
		System.out.println("gender of person is:"+c);
		
	}
}


