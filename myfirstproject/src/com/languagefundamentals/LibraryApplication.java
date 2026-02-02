package com.languagefundamentals;

import java.util.Scanner;

public class LibraryApplication {
	Scanner sc = new Scanner(System.in);
	int Bookid;
	String title;
	String author;
	double price;
	boolean isAvaliable = true;

	public LibraryApplication(int Bookid, String title, String author, double price,boolean isAvaliable) {
		this.Bookid = Bookid;
		this.title = title;
		
		this.author = author;
		this.price = price;
		//this.isAvailable = True;
	}
	void show() {
		System.out.println("Book id: "+Bookid);
		System.out.println("Book Title: "+title);
		System.out.println("Book author: "+author);
		System.out.println("Book price: "+price);
		
	}
	void barrowbook(){
		if(isAvaliable) {
			isAvaliable = false;
			System.out.println("The Book Barrowed:");
			}
		else {
			System.out.println("The Book Avalible::");
		}
		
	}
	void returnbooks(){
		isAvaliable = true;
		//System.out.println("Updated Books!!");
		System.out.println(title + "book has avalible");
		
	}
	

	public static void main(String[] args) {
		LibraryApplication o = new LibraryApplication( 101,"java","pavani",300,true);
		LibraryApplication o1 = new LibraryApplication( 102,"python","meg",200,true);
		
		o.show();
		o1.show();
		o.barrowbook();
		o.returnbooks();
		
	}

}
