package com.package1;
// for accssing public instance  data members from one class to another class is possible within the same package only.
//we can create obj form which class  can  accses(like  this ..Package1class t= new Package1class();)


public class Class2 {

	public static void main(String[] args) {
		Package1class t= new Package1class();
		System.out.println("calss2 in the same package");
		System.out.println(t.n);

	}

}
