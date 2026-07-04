package com.logicalstatements;

import java.util.Scanner;

public class MultipicationTableUsingFor {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number");
		int num1=sc.nextInt();
		System.out.println("Enter another number");
		int num2=sc.nextInt();
		for(int i=1;i<=num2;i++) {
			System.out.println(num1+ "X" + i+"="+(num1*i));
			
		}
		System.out.println("Main Method Ended");
		sc.close();
	}

}
