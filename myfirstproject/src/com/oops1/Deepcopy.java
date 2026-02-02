package com.oops1;

 class Employee{
	 String ename;
	 Adress add;
	 public Employee(String ename, Adress add) {
		super();
		this.ename = ename;
		this.add = add;
	 } // copy constractor
		public Employee( Employee emp1) {
			this.ename = emp1.ename;
			this.add = emp1.add;
			}
 }
class Adress{
	 String city;

	 public Adress(String city) {
		this.city = city;
	 }
	 Adress(Adress ads){
		 this.city = ads.city;
		 }
public class Deepcopy {
public static void main(String[] args) {
		Adress add1= new Adress("hyd");
		Employee emp1 =new Employee("pavani",add1);
		
		System.out.println(emp1.ename);
		//System.out.println(emp1.ads.city);
}
}
}
		
