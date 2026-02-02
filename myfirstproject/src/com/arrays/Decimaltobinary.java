package com.arrays;

public class Decimaltobinary {
	public static void main(String[] args) {
			String s = " " ;
			 int num =10;
//			int rev=0;
			int r = 0;
			while (num> 0) {
				r =num % 2;
				num = num/2;
				s  = r + s;
				}
			System.out.println(s);
	}

}
