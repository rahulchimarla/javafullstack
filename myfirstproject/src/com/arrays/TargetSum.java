package com.arrays;

public class TargetSum {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 4, 7, 11, 15,36,54,90 };
		int target = 90;
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int sum = arr[left] + arr[right];
			if(sum==target) {
				System.out.println("Pair found"+" "+arr[left] + " and "+arr[right]);
				return;
			}
			else if(sum<target) {
				left++;
			}else {
				right--;
			}
		}
		System.out.println("no pair found");
	}
}
