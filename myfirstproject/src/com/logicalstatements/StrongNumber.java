package com.logicalstatements;

import java.util.Scanner;

public class StrongNumber {
	static boolean IsStrong(int n) {
		int temp = n;
		int sum = 0;
		while (temp > 0) {
			int rem = temp % 10;
			int fact = 1;
			for (int i = 1; i <= rem; i++) {
				fact = fact * i;
			}

			sum = sum + fact;
			temp = temp / 10;
		}

		return sum==n;

	}

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  a number");
		int n = sc.nextInt();
		boolean status = IsStrong(n);
		if (status) {
			System.out.println("Given Number Is Strong Number");
		} else {
			System.out.println("Given Number is Not a Strong Number");
		}
		sc.close();
	}

}
