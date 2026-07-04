package com.oops;

class Book implements Cloneable {

	String BookName;
	Author Author;


	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	public Book(String BookName,Author Author) {
		this.BookName=BookName;
   this.Author=Author;
	}

}

class Author {
	String AuthorName;

	public Author(String AuthorName) {
		this.AuthorName = AuthorName;
	}
}

public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException  {

		Author add = new Author("Nag");
		Book b1 = new Book("jo",add);
		
		System.out.println("AuthorName" + b1.Author.AuthorName);
		System.out.println(b1.BookName);
		
		Book b2 = (Book) b1.clone(); 
		System.out.println("AuthorName" + b2.Author.AuthorName);
		System.out.println(b2.BookName);
		
		b2.BookName="King";
		b2.Author.AuthorName="Rahul";
		System.out.println("AuthorName" + b2.Author.AuthorName);
		System.out.println(b2.BookName);
		
		
	}

}
