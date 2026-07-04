package com.arrays;

public class CopyArray {
	// WAP to to copy array elements into another array
	public static void main(String[] args) {
		int arr[] = { 10, 20, 3, 0, 40, 50 };
		int a[] = new int [ arr.length ];
		for (int i = 0; i <arr.length; i++) {
			a[i] = arr[i];
		}
		System.out.println("Copied elements");
		for (int element : a) {
			System.out.print(element+" ");
		}

	}

}
