package com.javaintro;

public class DetailsBank {
	static int counter=100;
	int accountNo;
	String name;
	double balance;
	void displayDetails() {
		System.out.println("AccountNo" + accountNo);
		System.out.println("Name:" + name);
		System.out.println("Balance:" + balance);
	}


	public static void main(String[] args) {
		DetailsBank b1= new DetailsBank();
		b1.accountNo=counter++;
		b1.name="rahul";
		b1.balance=5000;
		b1.displayDetails();
		
		DetailsBank b2= new DetailsBank();
		b2.accountNo=counter++;
		b2.name="suresh";
		b2.balance=55000;
		b2.displayDetails();
	}

}
