package com.inheritance;

public class Device {
	boolean power=true;
 void turnon() {
		power =true;
		System.out.println("Power on");
 }
 void turnoff() {
	 power = false;
	 System.out.println("Power off");
 }
 boolean ispower() {
	 return power;
 }
}
