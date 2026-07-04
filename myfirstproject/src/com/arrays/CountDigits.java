package com.arrays;

public class CountDigits {

	public static void main(String[] args) {
		int arr[] = { 2, 23, 12, 45, 222 };
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			int num = arr[i];
			while (num > 0) {
				int lastDigit = num % 10;
				if (lastDigit == 2) {
					count++;
				}
				num = num / 10;

			}
		}
		System.out.println(count);
	}

}
