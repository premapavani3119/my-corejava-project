
package com.Interfaces;

public interface InterfaceShoping {
	public abstract void address();

	public void workers();

	public void typeOfmodels();

	default void method1() {
		System.out.println("this is default method implemented by interfaces.");
	}

}
