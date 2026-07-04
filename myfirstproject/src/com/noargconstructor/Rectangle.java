package com.noargconstructor;

public class Rectangle {
	float length;
	float width;

	Rectangle() {
		System.out.println("no-arg constructor called");
		length = 4.5F;
		width = 3F;

	}

	public static void main(String[] args) {
		Rectangle r= new Rectangle();
		System.out.println("length of the rectangle"+r.length);
		System.out.println("width of the rectangle"+r.width);
	}

}
