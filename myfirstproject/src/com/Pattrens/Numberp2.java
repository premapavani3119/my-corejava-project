package com.Pattrens;

public class Numberp2 {
	    	    public static void main(String[] args) {
	    	        int start = 1, end = 4;

	    	        // Upper half
	    	        for (int i = 0; i < 4; i++) {
	    	            for (int s = 0; s < i; s++)
	    	                System.out.print("  ");
	    	            for (int j = i + 1; j <= end; j++)
	    	                System.out.print(j + " ");
	    	            System.out.println();
	    	        }

	    	        // Lower half
	    	        for (int i = 2; i >= 0; i--) {
	    	            for (int s = 0; s < i; s++)
	    	                System.out.print("  ");
	    	            for (int j = i + 1; j <= end; j++)
	    	                System.out.print(j + " ");
	    	            System.out.println();
	    	        }
	    	    }
	    
	    }


