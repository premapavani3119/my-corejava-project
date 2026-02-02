package com.oops1;

public class Encapsulationexample {
		private int empno;
		private String cname;
		private int eage;
		
		public void setempno( int empno) {
			this.empno= empno;
		}
		public int getempno() {
			return empno;
		}
		public void setcname( String cname) {
			this.cname= cname;
		}
		public String  getcname() {
			return cname;
		}
		public void seteage(int eage) {
			this.eage = eage;
		}
		public int geteage() {
			return eage;
		}
	}
class Empdeatails{

		public static void main(String[] args) {
			Encapsulationexample  obj = new Encapsulationexample();
			obj.setempno(101);
			obj.setcname("pavani");
			obj.seteage(24);
			
			System.out.println(obj.getempno());
			System.out.println(obj.getcname());
			System.out.println(obj.geteage());
			
		}
	}


