package com.Interfaces;

public class TestAnimal {

	public static void main(String[] args) {
		Animal a = new Cat();
		System.out.println("cat info ******");
		a.eat();
		a.sleep();
		a.sound();
		a.walk();
		a.run();
		Animal.breath(); //interface static methods call only by using interface name not object reference varaible
		Animal a1 = new Dog();
		System.out.println("dog info*********");
		a1.eat();
		a1.sound();
		a1.sleep();
		a1.walk();
		a1.run();
		Animal m1 = new Monkey();
		System.out.println("monkey info!!");
		
		m1.eat();
		m1.sound();
		m1.walk();
		m1.sleep();
		m1.run();
		
}
}
