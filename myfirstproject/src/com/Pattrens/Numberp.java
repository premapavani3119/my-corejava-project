package com.Pattrens;

public class Numberp {
	    public static void main(String[] args) {
	        int max = 9;  // biggest line has 9 numbers

	        // Upper pyramid
	        for (int i = 1; i <= max; i += 2) {
	            for (int j = 1; j <= i; j++)
	                System.out.print(j);
	            System.out.println();
	        }

	        // Lower inverted pyramid
	        for (int i = max - 2; i >= 1; i -= 2) {
	            for (int j = 1; j <= i; j++)
	                System.out.print(j);
	            System.out.println();
	        }
	    }
	}
