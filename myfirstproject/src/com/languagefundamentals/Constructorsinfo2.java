package com.languagefundamentals;

// this() is used for call another constructor in the same class
//super() is used for call parent class constructor.
public class Constructorsinfo2 {
	String name;
	int age;

	public Constructorsinfo2(String name) {
		this.name = name;
		System.out.println("parant class one arg constructor");
	}

	Constructorsinfo2() {
		System.out.println("default constructor");
	}

	Constructorsinfo2(String name, int age) {
		super();
		this.name = name;
		this.age = age;
		System.out.println("parameterized constructor");
	}
}

class Constructorsinfo3 extends Constructorsinfo2 {
	int id;
	int salary;

	Constructorsinfo3() {
		super();//call parent class constructor 

		System.out.println("child class default constructor");
	}

	Constructorsinfo3(int id, int salary) {
		this.salary = salary;
		System.out.println(" child class two arg constructor");
		System.out.println(age);

	}

	public static void main(String[] args) {
		Constructorsinfo3 obj1 = new Constructorsinfo3(101, 200000);

	}

}
