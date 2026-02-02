package com.oops1;

import java.util.Scanner;

public class HotelRoomBooking2 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		HotelRoomBooking h1 = new HotelRoomBooking();

		System.out.println("Enter the room number: ");
		h1.setRoomnumber(sc.nextInt());
		sc.nextLine();

		System.out.println("Enter the guestname:");
		h1.setGuestname(sc.nextLine());

		System.out.println("Enter the roomtype(stantard/Duplex): ");
		h1.setRoomtype(sc.next());

		if (h1.isroombooking()) {
			System.out.println("Room Booked Succesfully  details below: ");
			System.out.println("RoomNumber: " + h1.getRoomnumber());
			System.out.println("guestname: " + h1.getGuestname());
			System.out.println("Room type " + h1.getRoomtype());
			System.out.println("RoomPrice is: " + h1.getRoomprice());
		} else {
			System.out.println("Room Already Booked ");
		}
	}
}
