package com.logicalstatements;

import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter UserName");
		String Username = sc.nextLine();
		System.out.println("Enter Password");
		String Password = sc.nextLine();
		if (Username.equals("admin") && Password.equals("1234")) {
			System.out.println("login success");

		} else {
			System.out.println("login failed");
		}
		System.out.println("main method ended");
		sc.close();
	}

}
