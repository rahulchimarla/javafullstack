package com.operators;

public class Unary {

	public static void main(String[] args) {
		int x = 2;
		int y = x++ + ++x + x++ + x + --x + x++ + ++x;
		System.out.println("x:" + x);
		System.out.println("y" + y);
	}

}
