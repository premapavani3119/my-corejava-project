package com.inheritance;

public class Sdevice extends Device {
	//public class SmartDevice extends Device {
		void usedevice() {
			if (ispower()) {
				System.out.println("power oned");
			} else {
				System.out.println("power offed");
			}
		}
	}


