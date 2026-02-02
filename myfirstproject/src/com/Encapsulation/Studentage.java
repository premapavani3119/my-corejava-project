package com.Encapsulation;

public class Studentage {
	private String name;
	private int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age > 0) {
			this.age = age;
		} else
			System.out.println("invalid age");
	}

	public static void main(String[] args) {
		Studentage obj = new Studentage();
		obj.setName("pavani");
		obj.setAge(29);

		System.out.println("person name: " + obj.getName());
		System.out.println("person age: " + obj.getAge());

	}

}
