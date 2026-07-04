package com.arrays;
//WAP to print Array in Reverse Order..? 

public class ReverseOrder {

	public static void main(String[] args) {
		int arr[] = { 20, 30, 40, 60 };
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i]+" ");
		}
	}

}
