package com.logicalstatements;

import java.util.Scanner;

public class Charcheck {

	public static void main(String[] args) {
		
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter input");

			char ch = sc.next().charAt(0);

			if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {

				System.out.println("Alphabets");
			} else if ((ch >= '0' && ch <= '9')) {

				System.out.println("number");
			} else {

				System.out.println("special charcater");

			}
			sc.close();

	}

}
