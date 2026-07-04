package com.parameterisedconstructor;

public class Rectangle {
	double length;
	double width;
	static double area;

	Rectangle(double length, double width, double area) {
		System.out.println("Parametrised constructor called");
		this.length = length;
		this.width = width;
		area = length * width;
		System.out.println("area of rectangle :" + area);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Rectangle r = new Rectangle(12, 8, area);
		System.out.println("Length of the Rectangle" + r.length);
		System.out.println("Width of the Rectangle" + r.width);
		System.out.println("Main method ended");
	}

}
