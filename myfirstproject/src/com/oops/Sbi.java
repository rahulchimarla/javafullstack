package com.oops;

public class Sbi extends Bank {

	@Override
	double getInterestRate() {
		return 6.5;
	}

	public static void main(String[] args) {

		Sbi sbi = new Sbi();
		System.out.println("SBI INTEREST RATE IS:" + sbi.getInterestRate());
	}

}
