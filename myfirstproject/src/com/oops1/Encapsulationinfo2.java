package com.oops1;

public class Encapsulationinfo2 {
	private String name;
	private int sal;

	public Encapsulationinfo2(String name, int sal) {
		//super();
		this.name = name;
		this.sal = sal;
	}

	void show() {
		System.out.println("name: " + name);
		System.out.println("sal: " + sal);

	}

	public static void main(String[] args) {
		Encapsulationinfo2 o = new Encapsulationinfo2("pavani", 10000);
		Encapsulationinfo2 obj2 = new Encapsulationinfo2("meg", 20000);

		o.show();
		o.show();
	}

}
