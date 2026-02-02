package com.javaintro;
import java. util.Scanner;

public class Stringp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String str = sc.nextLine();
		str = str.toLowerCase();
		String reversed = "";
		for(int i = str.length() -1; i >= 0; i--) {
			reversed +=str.charAt(i);
		}
			if(str.equals(reversed)) {
				System.out.println("the string  is palindrome");
				
			}
			else {
				System.out.println("the string is not palindrome");
			}
			
		}
	}


