package com.oops1;

public class EncapStudent {
	private int  stuid;
	private String sname;
	private String course;
	private double Totalfee;
	double paidfee=0;
	double getTotalfee() {
		return Totalfee;
	}
	void setTotalfee(double totalfee) {
		Totalfee = totalfee;
	}
	String getCourse() {
		return course;
	}
	void setCourse(String course) {
		this.course = course;
	}
	String getSname() {
		return sname;
	}
	void setSname(String sname) {
		this.sname = sname;
	}
	int getStuid() {
		return stuid;
	}
	void setStuid(int stuid) {
		this.stuid = stuid;
	}

void payfee(int pfee) {
	if( pfee>0 && pfee<Totalfee) {
		
		System.out.println("Now I will pay " +pfee);
	}
}
	double getremainingfee(int paidfee) {
		return Totalfee - paidfee;
	}
		
}

