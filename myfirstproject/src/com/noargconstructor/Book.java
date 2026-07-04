package com.noargconstructor;

public class Book {
	String title;
	double price;
	Book(){
		title="Dance of the Dargons";
		price=1199.50;
		System.out.println("No-arg constructor called");
	}
	public static void main(String[] args) {
		Book b=new Book();
		System.out.println("Title of the Book :"+b.title);
		System.out.println("Price of the book"+b.price);
		

	}

}
