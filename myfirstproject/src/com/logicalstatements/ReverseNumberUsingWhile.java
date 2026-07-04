package com.logicalstatements;

import java.util.Scanner;

/// WAP to print Reverse Number of a Given Number ..?
///input : 345 
///output : 543 
public class ReverseNumberUsingWhile {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		int rev=0;
		int r=0;
		while(num>0) {
			r=num%10;
			rev=rev*10+r;
			num=num/10;
		}
		System.out.println("Reverse Number is:"+rev);
		sc.close();
		System.out.println("Main method ended");
	}

}
