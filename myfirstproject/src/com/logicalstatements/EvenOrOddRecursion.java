package com.logicalstatements;

import java.util.Scanner;

public class EvenOrOddRecursion {
	static int findevenorodd(int a) {
		if (a % 2 == 0) {
			return 1;
		}
		return 0;
	}

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  a Number");
		int a = sc.nextInt();
		int evenorodd = findevenorodd(a);
		if (evenorodd == 1) {
			System.out.println("Given Number is Even");
		} else {
			System.out.println("Given Number is ODD");
		}
	sc.close();
	}

}
