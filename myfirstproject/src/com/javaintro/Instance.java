package com.javaintro;
// print static ,instance methods without crating obj inside methods or main method.

public class Instance {
	public static void staticmethod1() {

		System.out.println("static method");

	}

	static {
		System.out.println("static block");
		Instance i2 = new Instance();
		i2.instancemethod();
		staticmethod1();
	}
	//public static void staticmethod1() {

		//System.out.println("static method");

	//}
	

	public void instancemethod() {
		

		System.out.println("instance method ");
	}
	

	public static void main(String[] args) {
		// i2.staticmethod1();
		// Instance i3 = new Instance();
		// Instance.instancemethod();
		System.out.println(" this ismain method");

	}

}
