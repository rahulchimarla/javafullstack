package com.defaultconstructor;

public class PrimitiveDataTypes {
	byte b;	
	short s;
	int a;
	long l;
	float f;
	double d;
	boolean boo;
	char ch;
	PrimitiveDataTypes(){
		System.out.println("default constructor");
		
	}
	void show() {
		System.out.println("Default value of byte is:"+b);
		System.out.println("Default value of short is:"+s);
		System.out.println("Default value of int is:"+a);
		System.out.println("Default value of long is:"+l);
		System.out.println("Default value of float is:"+f);
		System.out.println("Default value of double is:"+d);
		System.out.println("Default value of boolean is:"+boo);
		System.out.println("Defalut value of char is:"+ch);
	}
	public static void main(String[] args) {
		PrimitiveDataTypes p=new PrimitiveDataTypes();
		p.show();
	}

}
