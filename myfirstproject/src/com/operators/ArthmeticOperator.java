package com.operators;

public class ArthmeticOperator {
	 static int a=5;
	 static int b=10;
	
	static int add(int a,int b) {
		return(a+b);
	}
	static int sub(int a,int b) {
		return(b-a);
	}
	static int mul(int a,int b) {
		return(a*b);
		
	}
	static int div(int a,int b) {
		return(b/a);
	}
	static int mod(int a,int b) {
		return(b%a);
	}
	public static void main(String[] args) {
		System.out.println("Addition:"+add(a,b));
		System.out.println("Diffrence:"+sub(a,b));
		System.out.println("Product:"+mul(a,b));
		System.out.println("Quient:"+div(a,b));
		System.out.println("remainder:"+mod(a,b));
	}

}
