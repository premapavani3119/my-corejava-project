package com.oops1;

import java.util.Scanner;

public class HotelRoomBooking {
	static Scanner sc = new Scanner(System.in);
	private int Roomnumber;
	private String guestname;
	private String roomtype;
	private double roomprice;
	private boolean isBooked;;

	public void setRoomnumber(int roomnumber) {
		if (roomnumber > 0) {
			this.Roomnumber = roomnumber;
		} else {
			System.out.println("invalid room number");
		}
	}

	public int getRoomnumber() {
		return Roomnumber;
	}

	public void setGuestname(String guestname) {
		if (guestname != null && !guestname.trim().isEmpty()) {
			this.guestname = guestname;
		} else {
			System.out.println("Invalid guestName");
		}
	}

	public String getGuestname() {
		return guestname;
	}


	public void setRoomtype(String roomtype) {
		if (roomtype.equalsIgnoreCase("standard")) {
			this.roomtype = roomtype;
			this.roomprice = 2000;
		} else if (roomtype.equalsIgnoreCase("Duplex")) {
			this.roomtype = roomtype;
			this.roomprice = 30000;
	 	} else {
			System.out.println("Invalid Room type!!");
		}
	}

	public String getRoomtype() {
		return roomtype;
	}
	public double getRoomprice() {
	    return roomprice;
	}


public boolean isroombooking() {
		if(!isBooked) {
			isBooked = true;
			return isBooked;
		}
		else {
			isBooked = false;
		return false;
	}
}
}
