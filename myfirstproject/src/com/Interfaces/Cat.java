package com.Interfaces;

public class Cat implements Animal{

	@Override
	public void sound() {
		System.out.println("cat make a sound like Wayavvv");
	}
	@Override
	public void walk() {
		System.out.println("cat walk like a cat");
	}

	@Override
	public void eat() {
		System.out.println("cat eat rat");
		
	}

	@Override
	public void sleep() {
		System.out.println("cat can not run");
	}

}
