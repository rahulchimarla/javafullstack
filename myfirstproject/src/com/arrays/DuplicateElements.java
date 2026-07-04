package com.arrays;

public class DuplicateElements {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int arr[]= {7,8,10,8,7,5,4,7,8,7,8};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[j]);
				}
			}
		}
	}

}
