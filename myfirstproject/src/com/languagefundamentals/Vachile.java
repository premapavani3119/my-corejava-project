package com.languagefundamentals;

public class Vachile {
	String type;

	public Vachile(String type) {
		this.type = type;
		System.out.println("single arg con called ");
		
	}
	class car extends Vachile{
		String Brand;
		car(String type,String brand){
			super(type);
			this.Brand = brand;
			System.out.println("car constructor called: " + brand);
		}
		class Electrical extends car{
			int battarycapacity;
			Electrical(String type,String brand,int battarycapacity){
				super(type,brand);
			this.battarycapacity = battarycapacity;
			}
			void display() {
				System.out.println("type: "+type);
			System.out.println("Brand: "+Brand);
			System.out.println("battarycapacity : "+battarycapacity);
			}
			
			public static void main(String[] args) {
				Electrical e1 =  new Electrical( "2 wheelar","Mahendra",100);
				e1.display();
			}
		
	}

}
