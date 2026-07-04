package com.logicalstatements;

import java.util.Scanner;

public class FizzBuzz {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Number");
		int num=sc.nextInt();
		 if(num%3==0 && num%5==0) {
			System.out.println("Number is FizzBuzz");
		}
		 else if(num%3==0) {
			System.out.println("Number is Fizz");
		}
		else if(num%5==0) {
			System.out.println("Number is Buzz");
		}
		
		else {
			System.out.println(num);
		}
		
		 sc.close();
	}

}
