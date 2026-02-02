package com.expectionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class CheckedExpinfo1 {

	public static void main(String[] args)  throws ArithmeticException{
		
			System.out.println("main method started");
			try {
				// FileNotFountException
				FileReader f = new FileReader("C:\\Users\\Admins\\Documents\\fileIo\\p.txt");
				//ArthematicException
				//System.out.println(10/0);
				int a = f.read();
				while(a != -1) {
					System.out.println((char) a);
					a= f.read();
				
				Thread.sleep(9);//InterruptedException
				}
			}
			catch(InterruptedException ie) {
				System.out.println("ie Exception");
			}
			//catch(FileNotFoundException fe) {
				//System.out.println(" FileNotFoundException");
		//	}
			catch(Exception e ) {
						 System.out.println("catch block");
					 }
			}
	}


	

	

