package com.languagefundamentals;

public class Library {
	static int libid = 100;
	int memberid;
	int booksissued;
	static int maxbooks;
	
	//static block
	static{
		maxbooks = 5;
		System.out.println("-----------------Welcome To Library--------------------");
	}
	//instance block
		void instanceblock(){
		 memberid = libid++;
// here libid is static varaible  its acts as globel counter.. all student can share one library..then it is shared object.
//memberid is instance varaible unique for every student it can change from stuent to student.
	}
		//staticmethod
		 static void showlibrule(){
			 System.out.println("lib rule:  for every student take  only 5  books");
			 
		 }
		 //instance method
		 void studentdeatails() {
		 System.out.println("student memberId : " + libid);
		 System.out.println("books issued for student : " + booksissued);
		 System.out.println("Remaining books: " + (maxbooks - booksissued));
		 }
		 public static void main(String[] args) {
			 Library obj1 = new Library();
			 obj1.showlibrule();
			 obj1.booksissued = 2;
			 obj1.studentdeatails();
			 
			 Library obj2 = new Library();
			 obj2.booksissued = 4;
			 obj2.instanceblock();
			 obj2.studentdeatails();
		
	}

}

