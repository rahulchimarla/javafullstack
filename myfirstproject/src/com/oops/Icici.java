package com.oops;

public class Icici extends Bank {

	@Override
	double getInterestRate() {
		return 7.5;
	}

	public static void main(String[] args) {
		Icici icici = new Icici();
		System.out.println("ICICI INTEREST RATE IS:" + icici.getInterestRate());
	}

}
