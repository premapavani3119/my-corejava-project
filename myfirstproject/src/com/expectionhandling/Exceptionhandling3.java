package com.expectionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class Exceptionhandling3 {

	public static void main(String[] args) throws IOException {
		
		 try { 
		FileReader fr = new FileReader("C:\\Users\\Admins\\OneDrive\\Desktop\\inputs\\input.txt");
		  int i =fr.read(); 
		  while(i != -1) {
			  System.out.println((char) i);
			   i =fr.read(); 
		  }
		 
		 fr.close();
		  System.out.println("main method"); 
		  } catch(IOException e) { 
			  System.out.println("File not found or path is wrong");
		  }
		    System.out.println("main method started");
    File f = new File("\"C:\\Users\\Admins\\Downloads\\compressjpeg.zip pavani1.txt");
    f.createNewFile();
}
    
}
