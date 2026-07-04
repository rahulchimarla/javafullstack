package com.logicalstatements;

import java.util.Scanner;

public class BinaryToDecimal {
		static void binaryTodecimal(int n) {
			int decimal=0;
			int base=1;
			while(n>0) {
				int r=n%10;
				decimal=decimal+(r*base);
				base=base*2;
				n=n/10;
			}
			System.out.println("Decimal Number Of Given Number is:"+decimal);
		}
	
	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
			binaryTodecimal(n);
			System.out.println("main method ended");
			sc.close();
			
	}

}
