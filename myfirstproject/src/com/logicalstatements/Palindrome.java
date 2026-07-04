package com.logicalstatements;

import java.util.Scanner;

public class Palindrome {
	static boolean findPal(int n) {
		boolean status = false;
		int rev = 0;
		int temp=n;
		int r = 0;
		while (n > 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;

		}
		if(temp==rev) {
			status=true;
		}
		return status;
	}

	public static void main(String[] args) {
		System.out.println("Main Methid started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		boolean status = findPal(n);
		if (status) {
			System.out.println("Given number is Palindrome");
		} else {
			System.out.println("Given Number is Not a Palindrome");
		}
		sc.close();
	}

}
