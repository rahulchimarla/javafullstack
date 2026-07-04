package com.arrays;

public class MaxandMinCount {

	public static void main(String[] args) {
		System.out.println("Main method started");
		int arr[] = { 10,15,-2,-6,-2,15,15,10,10};
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		int maxCount = 0;
		int minCount = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
				maxCount=0;
			}
			if (arr[i] < min) {
				min = arr[i];
				minCount=0;
			}
			if (arr[i] == max) {
				maxCount++;
			}
			if (arr[i] == min) {
				minCount++;
			}
		}

		System.out.println("Maximum number in given array is:" + max);
		System.out.println("Minimum number in given array is:" + min);
		System.out.println("MAXCOUNT IS:" + maxCount);
		System.out.println("MINCOUNT IS:" + minCount);
		System.out.println("Main method ended");
	}

}
