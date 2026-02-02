package com.oops1;

public class PremiumMember extends StudentMember {
	public PremiumMember(String name, int barrowedbooks) {
		super(name, barrowedbooks);

	}

	@Override
	double calculatefee() {
		int primium_member = getBarrowedbooks() * 5;
		return primium_member;
	}

}
