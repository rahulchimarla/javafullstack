package com.dailypratice;

import java.util.Scanner;

public class Testdemo2 {
	static boolean Isvoting(int age) {
		if (age > 18) {
			System.out.println("ELIGIBLE FOR VOTING");
			return true;
		} else {
			System.out.println("NOT ELIGIBLE FOR VOTING");
			return false;
		}

	}

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER AGE");
		int age = sc.nextInt();
		boolean status = Isvoting(age);
		System.out.println("status" + status);
		sc.close();
	}

}
