package com.oops;

public class TestBankAccount {

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.setBalance(1000);
		b.deposite(500);
		b.withdraw(300);
		
		System.out.println(b.getBalance());
	}

}
