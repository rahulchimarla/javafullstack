package com.oops;

public class Hdfc extends Bank {

	@Override
	double getInterestRate() {
		return 7.0;
	}

	public static void main(String[] args) {
		Hdfc hdfc = new Hdfc();
		System.out.println("HDFC INTEREST RATE IS:" + hdfc.getInterestRate());

	}

}
