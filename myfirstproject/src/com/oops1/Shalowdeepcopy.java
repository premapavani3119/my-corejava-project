package com.oops1;
class Shalowdeepcopy  implements Cloneable{
	int stuid;
	String sname;
	Address address;
	
    @Override
    protected Object clone()throws CloneNotSupportedException{
	return super.clone();
}
	public Shalowdeepcopy(int stuid, String sname, Address address){
		this.stuid = stuid;
		this.sname = sname;
		this.address = address;
	}
}

class Address{
	String city;
	
	public Address(String city) {
		this.city = city;
	}

	public class Main{

	public static void main(String[] args) throws CloneNotSupportedException { 
		System.out.println("Main method started");
		Address add1 = new Address("hyd");
		Shalowdeepcopy obj1 = new Shalowdeepcopy(101,"pavani",add1);
		System.out.println(obj1.stuid);
		System.out.println(obj1.sname);
		System.out.println(obj1.address);
		
		Shalowdeepcopy  obj2 = (Shalowdeepcopy) obj1.clone();
		
	}

	}
}
