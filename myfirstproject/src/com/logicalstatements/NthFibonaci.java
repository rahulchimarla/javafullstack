package com.logicalstatements;

import java.util.Scanner;

public class NthFibonaci {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a NUmber");
		int n = sc.nextInt();
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.println(n1 + " " + n2);
		for (int i = 1; i < n; i++) {
			n3 = n1 + n2;
			n1 = n2;
			n2 = n3;
		}

		System.out.println("Nth Fibonaci Number:" + n3);
		sc.close();
	}
}
