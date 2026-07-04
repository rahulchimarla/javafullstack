package com.logicalstatements;

import java.util.Scanner;

public class FactorialUsingRecursion {

	public static void main(String[] args) {
		System.out.println("Main Method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int num = sc.nextInt();
		int fact = findFact(num);
		System.out.println("Factorial of a given number is: " + fact);
		sc.close();
	}
	static int findFact(int num) {
		if(num==1) {
			return 1;
			
		}
		return num*findFact(num-1);
	}

}
