package com.package1;

public class Package1class {
	
	public int n = 10;
	int a;
	private String name = "pavani";
	 static int n1 = 100;
	protected int n2 = 1000;
	static {
		System.out.println("static block");
	}
	{
		System.out.println("instance block ");
	}

	public Package1class() { // con1
	 System.out.println("its is constructor of class1 in p1");
	 //System.out.println("access public data inside another class" + obj.n);

	 }
	public Package1class(int a) { // constructor2
		this.a=a;
		System.out.println("p1..class2 constructor"+a);
		//System.out.println("access public data inside another class" + obj.n);
		//note : default and protected varaibles can not access outside of the package
		//System.out.println("access default  data inside another class" + obj.n1);
		//System.out.println("access protected data inside another class" + obj.n2);
	}
	void dispay() {
		System.out.println(a);
	}
}

class Package1class2 {
	Package1class2(Package1class obj) { 
		System.out.println("p1..class2 constructor");
		System.out.println("access public data inside another class" + obj.n);
		System.out.println("access default  data inside another class" + obj.n1);
		System.out.println("access protected data inside another class" + obj.n2);
		
	}

	
		// Package1class o = new Package1class();
		// Package1class o1 = new Package1class();
		// Package1class2 non-static inner class, so it must be created using the object
		// of the outer class. i.e "o"..
		// Package1class2 c1 = o.new Package1class2();
		// Package1class2 c2 = o.new Package1class2();

		// o.m();
		// System.out.println(o.n);
		// System.out.println(o.name);

	}


