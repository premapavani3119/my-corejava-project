package com.Interfaces;

public class TestShoping {

	public static void main(String[] args) {
		kphbBranch k = new kphbBranch();
		k.address();
		k.workers();
		k.typeOfmodels();
		k.welcome();
		k.method1();
		System.out.println("***************************");
		Shopabs a = new AmeerpetBranch();// we can create object with parent class reference(Shopabs) and child class object
		//(AmeerpetBranch)
		a.address();
		a.workers();
		a.typeOfmodels();
		a.welcome();
		System.out.println("****************");
		Shopabs kon = new KondapurBranch();
		kon.address();
		kon.workers();
		kon.typeOfmodels();
		kon.welcome();
		

	}

}
