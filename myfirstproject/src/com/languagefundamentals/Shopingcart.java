package com.languagefundamentals;

public class Shopingcart {
	String itemName;
	double price;
	double  quantity;
	double discountamount;
	double totalcost;
	static {
		System.out.println("System initailized..");
		
	}
	 void calculateTotal(){
		totalcost= price * quantity;
		 System.out.println("\nitemName: " + itemName);
		 //System.out.println("\nprice: " + price);
		// System.out.println("\nquantity: " + quantity);
		 System.out.println("initial price of a item before discount: " + totalcost);
		 
		
	}
	 void applydiscount(){
		 discountamount= (totalcost  * 0.10);// calculate 10% discount
		 System.out.println("discount amount of an item : " +discountamount);
		 double finalprice = totalcost - discountamount;
		 System.out.println("After  10% discount item price: " +finalprice );
		 
		 
	 }
	 public static void main(String[] args) {
		Shopingcart obj1= new Shopingcart();
		obj1.itemName = "sugar";
		obj1.price = 300;
		obj1.quantity = 10;
		obj1.calculateTotal();
		obj1.applydiscount();
		
		
		Shopingcart obj2 = new Shopingcart();
		obj2.itemName = "greengram";
		obj2.price = 500;
		obj2.quantity = 5;
		obj2.calculateTotal();
		obj2.applydiscount();
		

	}

}
