package com.inheritance;
	public class Circle extends Areaofcircle{
		double radius;
		
		public Circle(double radius) {
			super();
			this.radius = radius;
		}
		@Override
		void getperimeter( int r){
		double  parea = 2* Math.PI * radius;
			System.out.println("area of perimeter: "+ parea);
		}
		@Override
		void getArea(int r) {
			double  areaofcircle=  Math.PI * radius * radius;
			System.out.println(areaofcircle);
		}
public static void main(String[] args) {
		Areaofcircle o = new  Circle(5);
		o.getperimeter(5);
		o.getArea(2);
	}
		}
	
