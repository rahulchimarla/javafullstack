package com.logicalstatements;

import java.util.Scanner;
//Q) WAP to print Factors or Divisors of a Given number ..?  
//A factor in mathematics is a number or algebraic expression 
//that divides another number or expression exactly, leaving no remainder.
//input : 6 
//output : 1 2 3 6 

//input : 12 
//output : 1 2 3 4 6 12 

//input : 28
//output : 1 2 4 7 14  28

public class FindFactors {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number ");
		int n = sc.nextInt();

		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
		sc.close();
	}

}
