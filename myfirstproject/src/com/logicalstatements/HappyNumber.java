package com.logicalstatements;

import java.util.Scanner;

public class HappyNumber {
	static boolean IsHappy(int n) {

		int rem = 0;
		while(n!=1&&n!=4) {
		int sum = 0;
		while (n > 0) {
			rem = n % 10;
			sum = sum + (rem*rem);
			n=n/10;
			
		}
		n=sum;
		}
		
		return n==1;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Stated");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		boolean status = IsHappy(n);
		if (status) {
			System.out.println("Given Number is Happy Number");
		} else {
			System.out.println("Given Number is Not Happy Number");
		}
		sc.close();
	}

}
