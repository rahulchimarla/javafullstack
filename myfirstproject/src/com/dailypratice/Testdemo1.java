package com.dailypratice;

import java.util.Scanner;

public class Testdemo1 {
	// WAP to find the ELigibility for a Voting Based on your age..?
	// Whenever the condition is true then only if block will execute otherwise no!!
	// Whenever we have only one statement after condition then we can use with out
	// {}.
	// Without {} will consider only one statement.

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age");
		int age = sc.nextInt();
		if (age > 18) {
			System.out.println("Congratulations");
			System.out.println("Your are Eligibile for voting");

		} else {
			System.out.println("inka time undhi");
		}
		sc.close();
		System.out.println("main method ended");
	}

}
