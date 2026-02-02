package com.oops1;

public class Car {
	String brand;
	int speed;
	void accelerate() {
		speed = speed + 10;
		System.out.println("accelerate speed after update: " + speed);
	}
	void brake() {
		speed = speed - 10;
		System.out.println("speed after brake : "+ speed);
	}
	 void display() {
		 if(speed ==100) {
			 System.out.println("max speed reached!!!");
		 }
	 }

	public static void main(String[] args) {
		Car c1= new Car();
		c1.accelerate();
		c1.accelerate();
		c1.accelerate();
		c1.accelerate();
		
		c1.brake();
		c1.display();
		
	}

}
