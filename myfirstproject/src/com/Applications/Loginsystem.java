package com.Applications;

import java.util.Random;
import java.util.Scanner;

public class Loginsystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String correctpassword = "Java123";
		Random obj = new Random();
		int r = obj.nextInt();
		int attempt =1;
		String pw;
		do {
			System.out.println("Enter password (Attempt " + attempt + " of 3):");
			pw = sc.next();
			
		if( pw.equalsIgnoreCase(correctpassword)) {
			System.out.println("Acess granted!!"); break;
			//break;
		}
		else {
			System.out.println("wrong password");
		}
		attempt++;
		}
		while(attempt<=3);
			if(!pw.equalsIgnoreCase(correctpassword)) {
			System.out.println("Account locked");
			}
		}
	}
