package com.javaintro;

public class Bank {
			
	int AccountNumber;
	String AccountHoldername;
	int Balance;
	static String Branch="KarimNagar";
	static String BankName="HDFC";

	public static void main(String[] args) {
		
		Bank bn =new Bank();
		bn.AccountNumber=2034927586;
		bn.AccountHoldername="Rahul";
		bn.Balance=2500;
		
		System.out.println("Accountnumber :"+bn.AccountNumber);
		System.out.println("AccountHolderName "+bn.AccountHoldername);
		System.out.println("Balance"+bn.Balance);
		System.out.println(Branch);
		System.out.println(BankName);
		
		Bank sc =new Bank();
		sc.AccountNumber=2034927568;
		sc.AccountHoldername="Nithish";
		sc.Balance=25000;
		
		System.out.println("Accountnumber :"+sc.AccountNumber);
		System.out.println("AccountHolderName "+sc.AccountHoldername);
		System.out.println("Balance"+sc.Balance);
		System.out.println(Branch);
		System.out.println(BankName);
		
		
		Bank ba =new Bank();
		ba.AccountNumber=2034927856;
		ba.AccountHoldername="Sai";
		ba.Balance=25500;
		
		System.out.println("Accountnumber :"+ba.AccountNumber);
		System.out.println("AccountHolderName "+ba.AccountHoldername);
		System.out.println("Balance"+ba.Balance);
		System.out.println(Branch);
		System.out.println(BankName);
		
		
		
		
		
		
		
		
	}

}
