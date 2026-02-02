package com.Labprograms;
import java.util.Scanner;

public class Evenfactorial {
	Scanner sc = new Scanner(System.in);

	void Primecheck() {
		System.out.println("Enter a num");
		int n = sc.nextInt();
		int count = 0;
		System.out.print("Factors of" + n + "are:");
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
				count++;
			}
		}

		if (count == 2) {
			System.out.println("\n" + n + "is prime number");
		} else {
			System.out.println("\n" + n + "composit number");
		}
	}

	void evenfact() {
		System.out.println("numbers even and  divisable by 60:");
		for (int i = 1; i <= 100; i++) {
			if (i % 2 == 0 && 60 % i == 0) {
				System.out.println(i);
			}
		}
	}

void main() {
		Evenfactorial o = new Evenfactorial();
		o.Primecheck();
		o.evenfact();

	}

}
