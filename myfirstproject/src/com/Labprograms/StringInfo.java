package com.Labprograms;

public class StringInfo {

	public static void main(String[] args) {
		String [] str= {"Tommy","Jhon","Tommy","Harry"};
		int count = 0;
		for(int i =0;i<str.length;i++){
			for(int j =0;j<str.length;j++) {
				str[i]==str[j];
				count++;
			}
			
		}

	}

}
