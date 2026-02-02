package com.oops1;

public class Order {
	private int orderid;
	private String itemname;
	private int quantity;
	private String orderstatus;

	// Constructor
	public Order(int orderid, String itemname, int quantity) {

		this.orderid = orderid;
		this.itemname = itemname;
		this.quantity = quantity;
		this.orderstatus = "Placed";
	}

	public int getOrderid() {
		return orderid;
	}

	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}

	public String getItemname() {
		return itemname;
	}

	public void setItemname(String itemname) {
		this.itemname = itemname;
	}

	public int getQuantity() {
		return quantity;
	}

	/*public void setQuantity(int quantity) {
		this.quantity = quantity;
		if (quantity <=0) {
			System.out.println("order status:  please provide valid quantity" );
			//System.out.println( "order" + orderid + "im ready To take orders");
		} else {
			 this.quantity = quantity;
			 System.out.println("order placed" );
		        
		   
		}
	}*/

	public String getOrderstatus() {
		return orderstatus;
	}

	public void setOrderstatus(String orderstatus) {
		this.orderstatus = orderstatus;
	}

	void updatOrderStatus(String newStatus) {
		if (orderstatus.equalsIgnoreCase("placed") && newStatus.equalsIgnoreCase("Preparing")){
			this.orderstatus = newStatus;
		}
		else if (orderstatus.equalsIgnoreCase("Preparing") && newStatus.equalsIgnoreCase("out of delivary")) {
//
                this.orderstatus=newStatus;
                }
		else {
		        System.out.println("Invalid status transition from " + orderstatus + " → " + newStatus);
		    }
		}
	

	public void showOrderDetails() {
		System.out.println("\n --- Order Details ---");
		System.out.println("Order ID : " + orderid);
		System.out.println("ItemName : " + itemname);
		System.out.println("quantity : " + quantity);
		//System.out.println("Order Status :" +orderstatus);
		
		
		if (quantity <= 0) {
	        System.out.println("Order Status : please provide valid quantity");
	    } else {
	        System.out.println("Order Status : " + orderstatus);
	    }
	}
	}


