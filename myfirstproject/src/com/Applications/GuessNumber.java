package com.Applications;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("🎯 WELCOME TO GUESS THE NUMBER 🎯");
		Random obj =  new Random(); // object creation for Random class
		int num = obj.nextInt(10)+1;
		/*System.out.println("Select deficulty level..");
		System.out.println("1-> Easy");
		System.out.println("2-> Medium");
		System.out.println("3-> Hard");
		System.out.println("Enter choice");
		int ch =sc.nextInt();
		switch(ch) {
		case 1 ->
		range =10;
		break;
		case 2->
		
		}
			System.out.println();*/
		
		int attemts = 1;
		int guessno=0;
		while(attemts<=3) {
			System.out.println("Attempt "+ attemts +" of 3 : ");
			guessno = sc.nextInt();
		
		if(guessno==num){
			System.out.println("congratulation your guess is correct!!");
		
		break;
		}
		else if(guessno<num) {
			System.out.println("low");
		}else {
			
			System.out.println("high");
		}
		attemts++;
		
	}
		if(guessno!=num) {
			System.out.println("  your 3 attemps completed..you loss the game!!");
			System.out.println("Random number is: " + num);
		}
	}

}
