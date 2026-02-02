package com.languagefundamentals;
//here  we call 2 methods indivually but we get deposit method() only.... the 

public class P2 {
	int bal=1000;
	void deposit(double amount) {
		bal= bal+ amount;
		//System.out.println(bal);
	}
	void show() {
		System.out.println("balance:" +bal);
	}
		public static void main(String[] args) {
			 P2 o = new P2();
			 P2 o2 = new P2();
		
			o.deposit(500);
			o2.show();
					
			

	}
}

	
