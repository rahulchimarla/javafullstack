package com.arrays;

public class SecondMaxAndMin {

	public static void main(String[] args) {
		System.out.println("Main method started");
		int arr[] = { 10, 15, -2, -6, -2, 15, 15, 10, 10,15 };
		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		int secondMin = Integer.MAX_VALUE;
		int maxCount = 0;
		int minCount = 0;
		int maxTotal = 0;
		int minTotal = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				secondMax = max;
				max = arr[i];
			} else if (arr[i] > secondMax && arr[i] != max) {
				secondMax = arr[i];
			}
			if (arr[i] < min) {
				secondMin = min;
				min = arr[i];
			} else if (arr[i] < secondMin && arr[i] != min) {
				secondMin = arr[i];
			}

		}
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == secondMax) {
				maxCount++;
			}

			if (arr[i] == secondMin) {
				minCount++;
			}
		}
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == max) {
				maxTotal++;
			}

			if (arr[i] == min) {
				minTotal++;
			}
		}
		System.out.println("Maximum Number in given array is:" + max);
		System.out.println("Second maximum number is:" + secondMax);
		System.out.println("Minimum Number in given array is:" + min);
		System.out.println("Second minimum number is:" + secondMin);
		System.out.println("maxconut of max number is:" + maxTotal);
		System.out.println("mincount of min number is:" + minTotal);
		System.out.println("Maxcount of secondmax IS:" + maxCount);
		System.out.println("Mincount of secondmin IS:" + minCount);
		System.out.println("Main method ended");
	}

}
