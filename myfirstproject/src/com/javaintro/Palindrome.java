package com.javaintro;
import java.util.Scanner;
 
public class Palindrome {
	//static method
	public static void checknumpalidrome(int num,String str) {
		int original = num;
		int reversed = 0;
		
		while(num > 0) {
			int d = num % 10;
			reversed= reversed * 10 + d;
			num = num/ 10;
		}
		
		if(original == reversed) {
			System.out.println(original   +  " the  num is palindrom");
		}
		 else {
			 System.out.println(original +  " the num is not palindrome");
			 Palindrome  obj = new Palindrome();
			 //call instance method inside the static method
			 obj.checkstringpalindrome(str,num);
				
		 }
	}
//instance method
	public void checkstringpalindrome(String str,int num){
		str = str.toLowerCase();
		String reversed = "";
		for(int i = str.length() -1; i >= 0; i--) {
			reversed +=str.charAt(i);
		}
		if(str.equals(reversed)) {
			System.out.println("The string  is palindrome");
		}
		else {
			System.out.println("The string is not palindrome");
		}
		//call static method inside the instance method
		checknumpalidrome(num,str);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int  num =sc. nextInt();
		sc.nextLine();

			
		System.out.println("Enter the word: ");
		String str = sc.nextLine();
		//create obj for  instance method
		Palindrome  obj = new Palindrome();
		obj.checkstringpalindrome(str,num);
		
		sc.close();
	}
}
			
	

					
					
		
	
	
