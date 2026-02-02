package com.languagefundamentals;

public class SchoolManagement {
	int sid;
	String sname;
	String sec;

	public SchoolManagement(int sid, String sname, String sec) {

		this.sid = sid;
		this.sname = sname;
		this.sec = sec;

	}

	SchoolManagement(SchoolManagement newid) {
		this.sid = newid.sid;
		this.sname = newid.sname;
		this.sec = newid.sec = "Bsec";
	}

	void showdeatails() {
		System.out.println("student id:" + sid);
		System.out.println("student name:" + sname);
		System.out.println("student sec:" + sec);
	}

	public static void main(String[] args) {
		SchoolManagement o2 = new SchoolManagement(1, "pavani", "Asec");

		System.out.println("Hestorical data");
		o2.showdeatails();
		System.out.println("------------------");
		SchoolManagement o3 = new SchoolManagement(o2);
		System.out.println("Current updated data");
		o3.showdeatails();

	}

}
