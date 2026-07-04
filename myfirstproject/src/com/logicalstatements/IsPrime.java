package com.logicalstatements;

import java.util.Scanner;

public class IsPrime {
	static boolean isPrime(int num) {
		boolean status = true;
		if (num == 0 || num == 1) {
			return false;
		}
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				status = false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number ");
		int num = sc.nextInt();
		boolean status = isPrime(num);
		if (status) {
			System.out.println("Given number is prime");
		} else {
			System.out.println("Given number is not prime");
		}
		sc.close();
	}

}
