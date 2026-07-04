package com.dailypratice;

import java.util.Scanner;

public class Testdemo7 {
	// WAP to print Weekday's Description Based on Week..?

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter week day");
		String week = sc.next().toLowerCase();
		switch (week) {
		case "mon" -> System.out.println("Lazy Day");
		case "tue", "wed", "thru" -> System.out.println("Routine Days");
		case "fri", "sat" -> System.out.println("weekend chill days");
		case "sun" -> System.out.println("Sunday Funday");
		default -> System.out.println("entered day is not available");
		}
		sc.close();
	}

}
