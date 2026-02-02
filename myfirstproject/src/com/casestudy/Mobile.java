package com.casestudy;

public class Mobile {
		private int mobileid;
		private  String brand;
		private String model;
		private double price;
		private int stock;
		public Mobile(int mobileid, String brand, String model, double price, int stock) {
			super();
			this.mobileid = mobileid;
			this.brand = brand;
			this.model = model;
			this.price = price;
			this.stock = stock;
		}

		void addStock(int qty) {
			if(qty>0) {
			stock = stock + qty;	
			System.out.println("stock updated sucessfully!!");
		}
		else {
			System.out.println("invalid stock");
		}
		}
		
	double sellphone(int qty) {
			if(qty>0 && qty<= stock) {
				stock = stock - qty;
				return qty *price;
			}
			else {
				System.out.println("error");
			}
			 return -1;
	}
	void display() {
		System.out.println("mobileid: " +mobileid);
		System.out.println("brand: " + brand);
		System.out.println("model : " + model);
		System.out.println("price : " + price);
		System.out.println("remaining stock: " + stock);
	}
	public static void main(String args[]){
		Mobile o = new Mobile(101,"redmi","nazro50",15000,10);
		o.addStock(10);
		o.sellphone(5);
		o.display();
		double bill = o.sellphone(5);
		System.out.println("Bill Amount: " + bill);

		
	}
	}




		



