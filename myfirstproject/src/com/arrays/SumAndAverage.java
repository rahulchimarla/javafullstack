package com.arrays;
//) WAP to find Sum and avg of all the marks from 10th class Student.

public class SumAndAverage {

	public static void main(String[] args) {
		int marks[]= {90,95,98,99,93,97};
		double sum=0;
		double avg=0;
		for(int i=0;i<marks.length;i++) {
			sum=sum+marks[i];
		}
		avg=sum/marks.length;

		System.out.println("Sum of marks is:"+sum);
		System.out.println("Average is:"+avg);
	}

}
