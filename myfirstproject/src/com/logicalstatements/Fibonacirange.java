package com.logicalstatements;

import java.util.Scanner;

public class Fibonacirange {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter range for printing Fibonaci from");
		int s = sc.nextInt();
		System.out.println("ENTER  ENDING RANGE ");
		int e = sc.nextInt();
		int n1 = 0;
		int n2 = 1;
		System.out.println(n1 + " " + n2);
		for (int i = s; i <= e; i++) {
			int n3 = n1 + n2;
			n1 = n2;
			n2 = n3;
			if (n3 >= s && n3 <= e) {
				System.out.println(n3);
			}
		}
		sc.close();  
	}

}
