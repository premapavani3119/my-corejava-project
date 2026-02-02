package com.expectionhandling;

import java.io.File;
import java.io.IOException;

public class Filecreation {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started!!");
		File f =  new File("C:\\Users\\Admins\\Downloads\\compressjpeg.zip pavani.txt");
		f.createNewFile();
		System.out.println("main method ended!!");
	}

}
