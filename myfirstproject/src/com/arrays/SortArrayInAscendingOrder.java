package com.arrays;

public class SortArrayInAscendingOrder {
	// WAP to sort an array in ascending order
	public static void main(String[] args) {
		System.out.println("Main method started");
		int arr[] = { 5, 2, 8, 1, 3 };
		int temp = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			boolean swapped = false;

			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {

					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;
				}

			}
			if (swapped == false) {
				break;
			}
		}
		System.out.println("Sorted Array");
		for (int a : arr) {
			System.out.print(a + " ");
		}
	}

}
	