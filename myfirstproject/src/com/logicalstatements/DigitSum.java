package com.logicalstatements;

import java.util.Scanner;

public class DigitSum {
				static int findDigitSum(int num) {
					int sum = 0;
					int r = 0;
					while(num>0) {
						r=num%10;
						num=num/10;
						sum=sum+r;
					}
					
					return sum;
				}
	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		
		int digitSum = findDigitSum(num);
		System.out.println("Digit Sum is:" + digitSum);
		sc.close();
		System.out.println("Main method ended");
	}

}
