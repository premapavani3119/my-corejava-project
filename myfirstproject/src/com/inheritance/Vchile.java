package com.inheritance;

/*Write a Java program to create a vehicle class hierarchy. 
 * The base class should be Vehicle, with subclasses Truck, Car and Motorcycle.
 *  Each subclass should have properties such as make(company), model, year, and fuel type. 
 *  Implement methods for calculating fuel efficiency, distance traveled, and maximum speed.
 */
class Vchile {
	String make;
	String fueltype;
	int year;
	String model;

	public Vchile(String make, String fueltype, int year, String model) {
		super();
		this.make = make;
		this.fueltype = fueltype;
		this.year = year;
		this.model = model;
	}

	double calefficency() {
		return 0;
	}

	double distancetraveled(double fuelused) {
		return fuelused * calefficency();
	}

	double maxspeed() {
		return 0;
	}
	void display() {
		System.out.println("make: " + make);
		System.out.println("model: " + model);
		System.out.println("year: " + year);
		System.out.println("fueltype: " + fueltype);
	}
}

class Truck extends Vchile {

	public Truck(String make, String model, int year, String fuelType) {
		super(make, model, year, fuelType);
	}

	@Override
	double calefficency() {
		return 20.0;
	}

	@Override
	double maxspeed() {
		return 90;
	}
}
class Car extends Vchile{
	 public Car(String make, String model, int year, String fuelType) {
		super(make, model, year, fuelType);
	}
	 @Override
	 double calefficency() {
			return 30.0;
		}
	 
	 @Override
	 double maxspeed() {
			return 140;
		}
	 }
 


