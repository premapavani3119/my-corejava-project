package com.oops1;

public class StudentMember extends LibraryMember {

	public StudentMember(String name, int barrowedbooks) {
		super(name, barrowedbooks);
		}
	@Override
	double calculatefee() {
		int premiumprice =getBarrowedbooks()* 2;
		return premiumprice;
		
}
}

	
		
	
	


