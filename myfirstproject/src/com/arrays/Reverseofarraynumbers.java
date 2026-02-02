package com.arrays;
//reverse of an array numbers

public class Reverseofarraynumbers {

	void array() {
		int[] arr = { 134, 275, 397, 438, 527 };
		System.out.println("reverse of an array numbers are :");
		for (int i = 0; i < arr.length; i++) {
			int rev = 0;
			int r = 0;
			int s = arr[i];
			while (s > 0) {
				r = s % 10;
				s = s / 10;
				rev = rev * 10 + r;
			}
			System.out.print(rev + " ");
		}
	}

	public static void main(String[] args) {
		Reverseofarraynumbers obj = new Reverseofarraynumbers();
		obj.array();

	}
}
