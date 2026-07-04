package com.logicalstatements;

import java.util.Scanner;

public class Max {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		System.out.println("Enter b number");
		int b = sc.nextInt();
		System.out.println("enter c number");
		int c = sc.nextInt();
		if (a > b && a > c) {
			System.out.println("largest number is a" + a);

		} else if (b > a && b > c) {
			System.out.println("largest number is b" + b);

		} else {
			System.out.println("largest is c" + c);
		}
		System.out.println("main method ended");
		sc.close();
	}

}
