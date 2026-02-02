package com.oops1;

public class Student1{
		public static void main(String args[]) {
			EncapStudent  obj =new EncapStudent();
			obj.setStuid(101);
			obj.setSname("pavani");
			obj.setCourse("JFS");
			obj.setTotalfee(30000);
			System.out.println("Student fee payment Status!!");
		
			System.out.println( "Student id :  " +obj.getStuid());
			System.out.println("Student Name:   " +obj.getSname());
			System.out.println( " Student course:  " +obj.getCourse());
			System.out.println("Student Totalfee is: " + obj.getTotalfee());
	
			

			obj.payfee(2000);
			//obj.getremainingfee(20000);
			double rp= obj.getremainingfee(20000);
			System.out.println("Remaining fee   "+ rp);
			
		}
}
		
