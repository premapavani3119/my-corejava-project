package com.languagefundamentals;

import java.util.Scanner;

public class Constructorspractice {
	Scanner sc = new Scanner(System.in);
	
	String title;
	String author;
	String RAM ;
	int price;

	public Constructorspractice() {
		System.out.println("It is default constructor");

	}
	Constructorspractice(String RAM){
		this.RAM = RAM;
	//	System.out.println("Enter the RAM size : ");
		//String s =sc.next();
		System.out.println("RAM size is : "+ RAM);
		
	}
	Constructorspractice(String RAM,int price){
		//calling  above constructor using this().
		this(RAM);
		this.price = price;
		//System.out.println("Enter the price:");
		//int p = sc.nextInt();
		System.out.println(" price :" + price);
		
	}
	

	Constructorspractice(String title, String author) {
		this.title = title;
		this.author = author;
		//System.out.println("title : "+ title);
		//System.out.println("author : " + author);

	}

	public static void main(String[] args) {
		new Constructorspractice("6gb");
		Constructorspractice o = new Constructorspractice("64gb",1000);
		//new Constructorspractice();
		//new Constructorspractice("6gb");
		//new Constructorspractice("6gb",1000);

	}

}
