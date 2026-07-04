package com.logicalstatements;

import java.util.Scanner;

public class NeonNumber {
	static boolean Isneon(int n) {
		int sqr = n * n;
		int sum = 0;
		int rem = 0;
		while (sqr > 0) {
			rem = sqr % 10;
			sqr = sqr / 10;
			sum = sum + rem;
		}
		if (n == sum) {
			return true;
		}else {

			return false;
		}

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check the number is Neon Number or Not");
		int n = sc.nextInt();
		boolean status = Isneon(n);
		if (status) {
			System.out.println("Given Number is Neon");
		} else {
			System.out.println("Given Number Is not Neon");
		}
sc.close();	}

}
