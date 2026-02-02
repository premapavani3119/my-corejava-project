
public class Hospital {
	private int patiantid;
	private  String patiantname;
	 private int daysofAdmited;
	  private double dailycharges;
	  private double medical_charges;
	  
public int getpatiantid() {
	return patiantid;
}
public void setpatiantid(int pid) {
	this.patiantid= patiantid;
}
	public String getPatiantname() {
		return patiantname;
}
  public void setPatiantname(String patiantname) {
		  this.patiantname = patiantname;  }
  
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
		  this.dailycharges = charges;  }


	  public double getMedicalcharges() {
		  return medical_charges;
	  }


	  public void setMedicalcharges(double medicalcharges) {
		  this.medical_charges = medicalcharges;
	  }
	 double calculateBill( int daysofAdmited,double dailycharges) {
		 medical_charges = daysofAdmited *  dailycharges;
		return  medical_charges ;
	}
	 void calculateDiscount() {
		 if(daysofAdmited >=5) {
		double  discountamount = medical_charges* 0.05/100;
		 }
		 else if(daysofAdmited>=10) {
			 double  discountamount = medical_charges* 0.10/100; 
		 }
	 else {
		 System.out.println("No discount Applicable");
	 }
 }
	 
	 
class hospital1{ 
	
public static void main(String[] args) {
	Hospital  obj = new Hospital ();
	obj.setpatiantid(101);
	obj.setPatiantname("janu");
	obj.setDaysofAdmited(12);
	obj.setCharges(2000);
	
	System.out.println("patiantid "+ obj.getpatiantid());
	System.out.println("patiantname : " + obj.getPatiantname());
	System.out.println("noof days staiying: " + obj.getMedicalcharges());
	System.out.println("dailycharge: " + obj.getCharges());
	System.out.println("totalbill : "+ obj.calculateBill(12,20000));
	//System.out.println("discountamount: " + obj.calculateDiscount());
}
	
}
		
	}


