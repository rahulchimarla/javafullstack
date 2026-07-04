package com.operators;

public class SwapWithAddition {

	public static void main(String[] args) {
		int a=10;
		int b=5;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("A="+a);
		System.out.println("B="+b);
	}

}
