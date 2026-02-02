package com.Interfaces;

public abstract class Shopabs implements InterfaceShoping{
		
	Shopabs (){// constractor
		System.out.println("Shopabs constructor called");
		
	}
	
	public abstract void salary();
	
	void  welcome() {
		System.out.println("welcome to shoping word!!!!!!");
	}

	@Override
	public void address() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void workers() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void typeOfmodels() {
		// TODO Auto-generated method stub
		
	}

}
