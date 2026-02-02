package com.oops1;

public class FoodDeliveryApp {

	public static void main(String[] args) {
		Order order = new Order(101,"Pizza",9);
		order.showOrderDetails();
	  // order.setQuantity(0);
		
		System.out.println();
		
		Order order1 = new Order(102,"biryani",0); 
		order1.showOrderDetails();
		//order1.setQuantity(7);
	
	}

}
