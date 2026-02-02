package com.languagefundamentals;

public class Constractorinfo {
	String cname;
	double units;
	double billamount;

	public Constractorinfo(String cname,double units,double billamount) {
	if(units>0 && units<100) {
		billamount = units * 1.5;
		System.out.println(billamount);
		}
	if(units>101 && units<300) {
		billamount = units * 2.5;
		System.out.println(billamount);
	}
	if(units>301 && units<500) {
			billamount = units * 4.0;
			System.out.println(billamount);
	}
	if(units>500) {
		billamount = units * 6.0;
		System.out.println(billamount);
	}else {
		System.out.println("invalid units");
	}
	} Constractorinfo(String cname) {
		this.units = 0;
		System.out.println("No consumption:");
	}
	
	
public static void main(String[] args) {
		
	}

}
