package com.arrays;

public class FindMissingNumbers {

	public static void main(String[] args) {

		System.out.println("main method started");
		int arr[] = { 1, 2, 4, 6, 7, 8, 10 };
		int max = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}

		for (int i = 1; i <= max; i++) {
			boolean found = false;
			for (int j = 0; j < arr.length; j++) {
				if (arr[j] == i) {
					found = true;
					break;
				}

			}
			if (!found) {
				System.out.print(i + " ");
			}

		}
	}
}