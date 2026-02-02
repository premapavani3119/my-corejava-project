package com.inheritance;

public class Main1 {
	public static void main(String[] args) {
		Vchile truck = new Truck("Tata", "LPT", 2020, "Diesel");
		Vchile car = new Car("herohonda", "LPT1", 2024, "petrol");
		System.out.println("truck deatails!!");
		truck.display();
		System.out.println("fuel efficency: " + truck.calefficency() + "km/h");
		System.out.println("distance travalled : " + truck.distancetraveled(10) + " km");
		System.out.println("max speed : " + truck.maxspeed() + " km");
		System.out.println("***********");
		System.out.println("car  deatails!!");
		car.display();
		System.out.println("fuel efficency: " + car.calefficency() + "km/h");
		System.out.println("distance travalled : " + car.distancetraveled(10) + " km");
		System.out.println("max speed : " + car.maxspeed() + " km");
	}
}
