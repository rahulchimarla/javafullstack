package com.logicalstatements;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int r = 0;
		int rev = 0;
		for (; n >0; ) {
			r = n % 10;
			rev = rev * 10 + r;
			n = n / 10;
		}
		System.out.println("Reverse number is:" + rev);
		sc.close();
		System.out.println("Main method ended");
	}

}
