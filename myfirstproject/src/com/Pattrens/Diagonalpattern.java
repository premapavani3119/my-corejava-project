package com.Pattrens;

public class Diagonalpattern {

	public static void main(String[] args) {
		String str = "Pavani";
		char ch = 'a';
		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 6; j++) {
	
			if (i == j || i+j == 5) {
					char s = str.charAt(i);
					System.out.print(s+" ");
				} 
				else {
					System.out.print(ch+ " ");
					
					ch++;
				}

			}
			System.out.println();

		}
	}
}
