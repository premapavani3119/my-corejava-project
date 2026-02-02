package com.Labprograms;

public class Powerofnum {
	static int powerofnum( int x,int y) {
		int result= 1;
		for(int i =1; i<y;i++) {
		result = result * x;	
		}
		return result;
		}
	public static void main(String[] args) {
		int a =2;
		int b =1;
		int c = 2;
		
		int inner = powerofnum(b,c);
		int outer =powerofnum(a,inner);
		System.out.println("result: " + outer);
		}
	}
