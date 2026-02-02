package com.Interfaces;

interface in1{
	void method1();
	void method2();
}
interface in2{
	void method2();
	void method3();
}
interface in3 extends in1,in2{
	
}
class TestInterface implements in3{

	@Override
	public void method1() {
		System.out.println("method1 from in1");
		
	}

	@Override
	public void method2() {
		System.out.println("method2 from in1");
	}

	@Override
	public void method3() {
		System.out.println("method3 from in2");
	}
	
}







public class MultibleInheritance {

	public static void main(String[] args) {
		in3 o= new TestInterface();
		o.method1();
		o.method2();
		//o.method3();

		
	}

}
