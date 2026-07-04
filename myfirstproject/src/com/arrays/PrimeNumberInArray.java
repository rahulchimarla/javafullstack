package com.arrays;

public class PrimeNumberInArray {

	public static void main(String[] args) {
		System.out.println("Main method started");
		int arr[] = { 3, 5, 6, 9, 11, 13, 15, 16, 19 };
		System.out.println("Prime numbers in given array are");
		for (int i = 0; i < arr.length; i++)

		{
			boolean isPrime = true;
			if (arr[i] <= 1) {

				isPrime = false;
			} else {
				for (int j = 2; j < arr.length; j++) {
					if (arr[i] % j == 0) {
						isPrime = false;
						break;
						
						
						
					}
				}
			}
			if (isPrime) {
				System.out.print(arr[i] + " ");
			}
		}

	}

}
