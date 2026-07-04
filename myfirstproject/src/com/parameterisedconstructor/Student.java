package com.parameterisedconstructor;

public class Student {
	int id;
	String name;
	Student(int id,String name){
		this.id=id;
		this.name=name;
		System.out.println("Parameterised constructor called");
		
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Student s =new Student(110,"Rahul");
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println("main method ended");
	}

}
