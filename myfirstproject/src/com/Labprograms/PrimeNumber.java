package com.Labprograms;
/*for loop can written like this for(int i=2;i*i<n;i++)
//√6 ≈ 2.44
So we only check:
2, 3   (because 3 * 3 = 9 > 6, so stop)
Now look at factor pairs of 6:
1 × 6
2 × 3
👉 The larger factors are 6 and 3
👉 The smaller factors are 1 and 2 (both < √6 ≈ 2.44)
This proves that:
✔ Any big factor (like 6 or 3)
has a pair factor (like 1 or 2)
that is less than √n.
✔ So checking beyond √n (like 3, 4, 5, 6...) is not needed.
it reduses the no.of iterations */

import java.util.Scanner;

public class PrimeNumber {
	static boolean isprime( int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i<=n;i++) {     // for loop can written like this for(int i=2;i*i<n;i++)
			if(n%i==0) {
				return false;
			}
		}
		return  true;
				
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num:");
		int n = sc.nextInt();
		if(isprime(n)){
			System.out.println("it is prime");
		}
		else {
			System.out.println("not prime");
		}
		System.out.println("******");
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				System.out.println("not prime ");
			} else {
				System.out.println("prime");
			}

		}
	}

}
