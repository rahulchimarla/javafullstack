package com.logicalstatements;


public class PossiblePrimeNum {
	 static boolean prime;

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		int n=11373;
		int temp=n;
		int divide=10;
		while(temp>0) {
			int temp1=n;
			divide*=10;
			temp1=10;
			while(temp1>=divide/10) {
				int r=temp1%divide;
				if(prime) {
				System.out.println(r);	
				}
				
			}
			temp1=temp1/10;
		}
		
	}
	

}
