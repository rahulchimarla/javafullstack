package com.javaintro;

import java.util.Scanner;

public class Add {

	public static void main(String[] args) {
		//int a=20;
		//int b=40;
	//	int sum=a+b;
	//	System.out.println("sum="+sum);
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int a= sc.nextInt();
		System.out.println("enter second number");
		int b=sc.nextInt();
		int sum=a+b;
		System.out.println("sum="+sum);
	}

}
