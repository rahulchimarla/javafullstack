package com.dailypratice;

import java.util.Scanner;

public class Testdemo4 {
	// WAP to find Grade of the Student Based on his Percentage of marks..?

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Percentage");

		double p = sc.nextDouble();
		if(p>100||p<0) {
			System.out.println("Invalid percentage");
		}
		else if(p>90) {
			System.out.println("GRADE A");
		}else if(p>80) {
			System.out.println("GRADE B");
		}else if(p>70) {
			System.out.println("GRADE C");
		}else if (p>60) {
		System.out.println("GRADE D");
		}else if(p>35) {
			System.out.println("Pass");
		}else {
			System.out.println("Fail");
		}
		sc.close();
	}

}
