package com.dailypratice;

import java.util.Scanner;
//note : If we can write individually but else we cannot write without if.

public class Testdemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Are you regular to classes");
		boolean areYouRegular = sc.nextBoolean();

		System.out.println("Are you completing assignments daily");
		boolean assignments = sc.nextBoolean();

		System.out.println("are you attending mock up interviews");
		boolean mockUp = sc.nextBoolean();

		if (areYouRegular && assignments && mockUp) {
			System.out.println("High Chance for getting job");
		} else {
			System.out.println("Pray to God");
		}
		sc.close();
		System.out.println("Main method ended");
	}

}
