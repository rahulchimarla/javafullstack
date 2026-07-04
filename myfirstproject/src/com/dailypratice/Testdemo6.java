package com.dailypratice;

import java.util.Scanner;

public class Testdemo6 {
	//WAP to find the Cricketer details based his jersey number ..? 

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Jersey Number");
		int jno=sc.nextInt();
		
		switch (jno) {
		case 7:
			System.out.println("Mahendra Singh Dhoni");
			System.out.println("Thala");
			System.out.println("Cool Captain");
			break;
		case 18:
			System.out.println("Virat Kohli");
			System.out.println("King");
			System.out.println("54 ODI Centuries");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			System.out.println("Hitman");
			System.out.println("Baap of PullShot");
			break;
		case 1:
			System.out.println("Kl Rahul");
			System.out.println("Klassy");
			System.out.println("Kind Person");
			break;
			default:
				System.out.println("Invalid Jersey Number");
				sc.close();
				
		}
	}

}
