package com.oops1;

class Item {
	String name;
	double price;
	int code;

	public Item(String name, double price, int code) {
		super();
		this.name = name;
		this.price = price;
		this.code = code;
	}
	boolean isfree(int code) {
		int rev = 0;
		int temp=code;
		while (code < 0) {
			
			int r = temp % 10;
			temp = temp / 10;
			rev = rev * 10 + r;
		}
		if (rev == code) {
			return true;
		}
		return false;
	}
}
class VendingMachine{
	int coin;
	String Item;

	public VendingMachine(int coin) {
		super();
		this.coin = coin;
	}
	 void byitem( Item i) {
		 if(i.isfree(coin)) {}
		 
			 
		 elseif(coin>=i.price){
			 
			 
		 }
		 }
		 
	 }
	
}

public class ItemBought {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
