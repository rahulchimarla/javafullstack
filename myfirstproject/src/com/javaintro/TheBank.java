package com.javaintro;

public class TheBank {
	static int counter = 101;
	int accountNo;
	String name;
	double balance;

	void setDetails(String n, double b) {

		accountNo = counter++;
		name = n;
		balance = b;

	}

	void displayDetails() {
		System.out.println("AccountNo" + accountNo);
		System.out.println("Name:" + name);
		System.out.println("Balance:" + balance);

	}

	public static void main(String[] args) {
		TheBank b1 = new TheBank();
		b1.setDetails("rahul", 500);
		b1.displayDetails();

		TheBank b2 = new TheBank();
		b2.setDetails("suresh", 450);
		b2.displayDetails();

	}

}
