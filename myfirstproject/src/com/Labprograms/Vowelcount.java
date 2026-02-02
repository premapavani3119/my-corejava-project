package com.Labprograms;

import java.util.Scanner;

public class Vowelcount {
	static Scanner sc = new Scanner(System.in);

	public static int countofvowels() {
		System.out.println("Enter the string: ");
		String s = sc.next();
		s = s.toLowerCase();
		
		
		
		int count = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;
			}
		}
		return count;
	}

	public static void main(String args[]) {
		System.out.println("count of vowels: " + countofvowels());
	}
}
