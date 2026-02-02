package com.oops1;
/**Today's assignment*

A hospital wants to store patient details and calculate the total hospital bill.
Each patient has an ID, name, number of days admitted, daily room charge, and medicine charge.
If the patient stays more than 5 days, a discount is given 5% and more than 10 days give 10%.

Fields:
Patient ID
Name
daysAdmitted
dailyCharges
medicine charges

Methods:
1.calculateBill 
2.CalculateDiscount
3.DisplayBill*/


public class Hospital {
	private int patiantid;
	private String patiantname;
	private int daysofAdmited;
	private double dailycharges;
	private double medical_charges;

	public Hospital(int patiantid, String patiantname, int daysofAdmited, double dailycharges,double medical_charges) {
		super();
		this.patiantid = patiantid;
		this.patiantname = patiantname;
		this.daysofAdmited = daysofAdmited;
		this.dailycharges = dailycharges;
		 this.medical_charges = medical_charges;
	}

	public int getpatiantid() {
		return patiantid;
	}

	public void setpatiantid(int pid) {
		this.patiantid = patiantid;
	}

	public String getPatiantname() {
		return patiantname;
	}

	public void setPatiantname(String patiantname) {
		this.patiantname = patiantname;
	}

	public int getDaysofAdmited() {
		return daysofAdmited;
	}

	public void setDaysofAdmited(int daysofAdmited) {
		this.daysofAdmited = daysofAdmited;
	}

	public double getCharges() {
		return dailycharges;
	}

	public void setCharges(double charges) {
		this.dailycharges = charges;
	}

	public double getMedicalcharges() {
		return medical_charges;
	}

	public void setMedicalcharges(double medicalcharges) {
		this.medical_charges = medicalcharges;
	}

	double calculateBill() {
		double personal_charge = daysofAdmited * dailycharges;
		double total_bill = personal_charge + medical_charges;
		double discountamount = calculateDiscount(total_bill);
		return total_bill - discountamount;
	}

	public double calculateDiscount(double total_bill) {
		if (daysofAdmited >= 10) {
			return total_bill * 0.10;
		} else if (daysofAdmited >= 5) {
			return total_bill * 0.05;
		}
		return 0;
	}
public double  getdiscount() {
	double personal_charge = daysofAdmited * dailycharges;
	double total_bill = personal_charge + medical_charges;
	double discountamount = calculateDiscount(total_bill);
	return discountamount;
}
	public void display() {
		System.out.println("patiantid: " + getpatiantid());
		System.out.println("patiantname : " + getPatiantname());
		System.out.println("noof days staiying: " + getDaysofAdmited());
		System.out.println("dailycharge: " + getCharges());
		System.out.println("Medicalcharges: " +getMedicalcharges());
		System.out.println("Discount Amout: "+ getdiscount());
		System.out.println("Toal bill after discount: "+ calculateBill());
	}
public static void main(String[] args) {
			Hospital p1 = new Hospital(101, "tam", 5, 20000,500);
			p1.display();
			System.out.println("************");
			Hospital p2 = new Hospital(101, "janu", 12, 20000,600);
			p2.display();
			
		}
	}

