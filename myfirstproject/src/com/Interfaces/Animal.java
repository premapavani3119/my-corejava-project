package com.Interfaces;

public interface Animal {
	public void sound();

	public void walk();

	public void eat();

	public void sleep();
	
	private void hello(){
		System.out.println("hello");
		System.out.println("hellooo212");
	}

	default void run() {
		System.out.println("most of the animal's can run!!");
		hello();
	}

	static void breath() {
		System.out.println(" for All animals can breath !!!!!!!!!!!!!!!!!");

	}
}
