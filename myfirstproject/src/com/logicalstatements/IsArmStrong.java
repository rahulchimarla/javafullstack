package com.logicalstatements;

import java.util.Scanner;

public class IsArmStrong {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Enter a Number");
		int n=sc.nextInt();
		boolean status=findArm(n);
		if(status){
			System.out.println("Given Number is ArmStrong");
		}
		else {
			System.out.println("Not An ArmStrong Number");
			sc.close();
		}

	}
		 static boolean findArm(int n) {
			 boolean status=false;
			 int rem=0;
			 int sumP=0;
			 int temp=n;
			 int length=String.valueOf(n).length();
			 while(n>0) {
				 rem=n%10;
				 n=n/10;
				sumP=(int) (sumP+Math.pow(rem, length));
				
			 }
			 if(sumP==temp) {
				 status =true;
			 }
			 return status;
		 }
}
