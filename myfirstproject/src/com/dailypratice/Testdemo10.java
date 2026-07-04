package com.dailypratice;

import java.util.Scanner;

public class Testdemo10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Category");
		String cato = sc.next();

		switch (cato) {
		case "veg" -> {
			System.out.println("enter  vegitem");
			String item = sc.next();
			switch (item) {
			case "tom" -> System.out.println("Tomato 1kg 30rs");
			case "pot" -> System.out.println("Potato 1kg 40rs");
			case "le" -> System.out.println("Leafs 500g 20rs");
			case "bri" -> System.out.println("Brinjal 1kg 50rs");
			default -> System.out.println("Entered Item not available");
			}
		}
		case "fruits" -> {
			System.out.println("Enter fruits");
			String fru = sc.next();
			switch (fru) {
			case "man" -> System.out.println("Mango 1kg 100rs");
			case "ba" -> System.out.println("Banana 12p 60rs");
			case "gr" -> System.out.println("Grapes 500g 90rs");
			default -> System.out.println("not available");
			}
		}
		}
		sc.close();
	}

}
