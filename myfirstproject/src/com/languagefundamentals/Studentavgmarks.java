package com.languagefundamentals;

public class Studentavgmarks {
	int m1 = 10;
	int m2 = 20;
	int m3 = 30;
	int m4 = 40;
	int m5 = 50;
	 int sum =m1+ m2+ m3+ m4+ m5;
	float avg=(float) sum/5; //convert int to float
	//float sum = (float) sum;
	
	public static void main(String[] args) {
		Studentavgmarks o = new Studentavgmarks();
		System.out.println("sum of the marks: " + o.sum);
		System.out.println("Average  marks of stuent: " + o.avg);
		}

}