package com.defaultconstructor;

public class Product {
	String pname;
	int pQ;
	double pp;
Product(){
	
}
void show() {
	System.out.println("Name of the Product"+pname);
	System.out.println("Product quantity"+pQ);
	System.out.println("Price of the product"+pp);
}
	public static void main(String[] args) {
		Product p= new Product();
		p.show();
	}

}
