package com.arrays;

public class StringMaxAndMin {

	public static void main(String[] args) {
		System.out.println("Main Method started");
		String arr[] = { "Dhoni", "Virat Kohil", "Sanju Samson", "Nithish Kumar Reddy", "Lokesh Rahul" };
		String max = arr[0];
		String min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].length() > max.length()) {
				max = arr[i];

			}
			if (arr[i].length() < min.length()) {
				min = arr[i];
			}

		}
		System.out.println("Maxmimum is:" + max);
		System.out.println("Minimum is:" + min);

	}

}
