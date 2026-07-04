package com.logicalstatements;

import java.util.Scanner;

public class ReverseNum {
	static int findReverseNum(int n) {
		int rev = 0;
		int r = 0;

		while (n > 0) {
			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;

		}

		return rev;

	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  a number");
		int n = sc.nextInt();
		int rev = findReverseNum(n);
		System.out.println("Reverse Number Of Given Number is:" + rev);
		sc.close();
	}

}
