package com.logicalstatements;

import java.util.Scanner;

public class FactUsingFor {
	// Q) WAP to print Multiplication of all the numbers..?
	// Q) WAP to print Factorial of a Given number using for loop ..? n!
	// input : number ex: 4
	// output : number ex: 24
	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		long num = sc.nextInt();
		long fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of Entered number is:" + fact);
		System.out.println("Main method ended");
		sc.close();
	}

}
