package com.logicalstatements;

import java.util.Scanner;

public class PerfectNum {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		boolean status = isperfect(n);
		if (status) {
			System.out.println("Given number is Perfect");
		} else {
			System.out.println("Given NUmber is Not Perfect");
		}
		sc.close();
	}

	static boolean isperfect(int n) {
		int sum = 0;
		boolean status = false;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == n) {
			status = true;
		}

		return status;
		
	}

}
