package com.expectionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;




public class Fileinfo {

	public static void main(String[] args) throws IOException  {
		System.out.println("main method started");
//		File f = new File("C:\\Users\\Admins\\Documents\\fileIo\\p.txt");
//		FileWriter fw= new FileWriter(f);
//		fw.write('a');
//		fw.append('\n');
//		fw.write(69);
//		fw.write('a');
//		fw.flush();
		
		
//		File f1 = new File("C:\\Users\\Admins\\Documents\\fileIo\\p1.txt");
//		FileWriter fw= new FileWriter(f1);
//		BufferedWriter bw = new BufferedWriter(fw);
//		fw.write("pavani");
//		fw.write("gud girl");
//		fw.write("1010");
//		bw.close();
//		bw.newLine();
//		fw.close();
//		// printwriter overcame the disadvantages of bufferedwriter,file writer
//		File f1 = new File("C:\\Users\\Admins\\Documents\\fileIo\\p2.txt");
//		PrintWriter pw= new PrintWriter(f1);
//		pw.println("gudmrg");
//		pw.println("3119");
//		pw.println(true);
//		pw.flush();
		
		
		File f = new File("C:\\Users\\Admins\\Documents\\fileIo\\p2.txt");
		FileReader fr = new FileReader(f);
		int i =fr.read();
				while(i != -1) {
					System.out.print((char) i);
					i =fr.read();
				}
;
		
	}

}
