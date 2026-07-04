package com.dailypratice;

import java.util.Scanner;

public class Testdemo8 {
	//WAP to find T-Shirt Description based on the T-Shirt size.?

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Tshirt Size");
		String tSize=sc.next().toLowerCase();
		switch(tSize) {
		case"s"->System.out.println("Small");
		case "m"->System.out.println("medium");
		case"l"->System.out.println("Large");
		case"xl"->System.out.println("extra large");
		default->System.out.println("not available");
		}
		sc.close();
	}
	

}
