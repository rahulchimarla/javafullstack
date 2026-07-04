package com.arrays;
////.Write a Java program using the sliding window technique to find the 
/// maximum sum of any contiguous subarray of size k in a given array.
//Input:
//arr = [2, 1, 5, 1, 3, 2]
//k = 3
//Output: 
//9
public class SlidingWindow {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int windowSum = 0;

        // First window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
