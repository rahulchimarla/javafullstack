package com.logicalstatements;

import java.util.Scanner;

public class FoodOrder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Open Main Menu");
		System.out.println("Pizza Burger Drinks");
		String main = sc.nextLine();
		switch (main) {
		case "pizza":
			System.out.println("select pizza");
			System.out.println("veg nonveg");
			String pizza = sc.nextLine();
			switch (pizza) {
			case "veg":
				System.out.println("Veg Pizza");
				break;
			case "non veg":
				System.out.println("Chicken Pizza");
				break;
			default:
				System.out.println("Pizza is not available");
				break;
			}
			break;

		case "burger":
			System.out.println("Select Burger");
			System.out.println("vegb  nonb");
			String burger = sc.nextLine();
			switch (burger) {
			case "vegb":
				System.out.println("Chicken Burger");
				break;
			case "nonb":
				System.out.println("Veg Burger");
				break;
			}
			break;
		case "drinks":
			System.out.println("select drink");
			System.out.println("coke juice");
			String drinks = sc.nextLine();
			switch (drinks) {
			case "co":
				System.out.println("coke");
				break;
			case "juice":
				System.out.println("juice slected");
				break;

			}
			break;
		default: {
			System.out.println("item not available");
		}

		}
		sc.close();
	}

}
