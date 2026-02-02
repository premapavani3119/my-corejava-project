package com.javaintro;
// print object count  those are  in main method//

public class ObjCount {
 static int count = 0;
	{
		count = count+1;
	}
	

	public static void main(String[] args) {
		ObjCount  obj1 = new ObjCount();
		System.out.println(obj1.count);
		ObjCount  obj2 = new ObjCount();
		ObjCount  obj3 = new ObjCount();
		
		
		//System.out.println(obj1.count);
		
		}

}
