package com.oops1;

public class LibraryMember {
	String name;
	int barrowedbooks;
	//int count =0;
	
	public LibraryMember(String name, int barrowedbooks) {
		super();
		this.name = name;
		this.barrowedbooks = barrowedbooks;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getBarrowedbooks() {
		return barrowedbooks;
	}
	public void setBarrowedbooks(int barrowedbooks) {
		this.barrowedbooks = barrowedbooks;
	}
	
	
	
double   calculatefee()
	{
	 return 0;
}
}

