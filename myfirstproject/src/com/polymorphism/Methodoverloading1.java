package com.polymorphism;

public class Methodoverloading1 {
	void getcarea(double  r ) {
		double ac= Math.PI * r * r;
		System.out.println("area of circle: " +ac);
	}
	void getatriangle(double b,float h) {
		double at = 0.02 * b * h;
		System.out.println("area of Traingle: " +at);
	}
	void getarec(float l,double b) {
		double arec = l * b;
		System.out.println("area of rectangle: " + arec);
	}
	void getasquare(float s) {
		double  as = s * s;
		System.out.println("area of squre: " + as);
	}
	

	public static void main(String[] args) {
		Methodoverloading1 o = new Methodoverloading1();
		o.getarec(20.0f,5.9);
		o.getcarea(34);
		o.getatriangle(4.0, 7.8f);
		o.getasquare(6.2f);
	}

}
