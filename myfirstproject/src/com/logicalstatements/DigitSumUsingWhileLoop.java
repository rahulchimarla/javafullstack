package com.logicalstatements;

import java.util.Scanner;

//WAP to print digit sum of a Given number  ..? 
//input is : 123 
//output is : 6
public class DigitSumUsingWhileLoop {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int num = sc.nextInt();
		int r = 0;
		int sum = 0;

		while (num > 0) {
			r = num % 10;

			num = num / 10;

			sum = sum + r;
		}

		System.out.println("Sum of Digits of Entered Number is:" + sum);
		sc.close();
	}

}
