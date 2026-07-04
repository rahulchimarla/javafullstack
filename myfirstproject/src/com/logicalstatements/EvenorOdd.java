package com.logicalstatements;

import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		System.out.println("Main method started");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number:");
		int a = sc.nextInt();
		if (a % 2 == 0) {
			System.out.println("Number is even");
		} else {
			System.out.println("Number is odd");

		}
		System.out.println("Main method ended");
		sc.close();
	}

}
