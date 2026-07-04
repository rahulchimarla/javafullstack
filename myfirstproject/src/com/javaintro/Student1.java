package com.javaintro;

public class Student1 {
	int id;
	String name;
	float marks;
	void setDetails(int i,String n,float m) {
		id=i;
		name=n;
		marks=m;
	}
	void displayDetails() {
		System.out.println("Student Id:"+id);
		System.out.println("Student Name:"+name);
		System.out.println("Student Marks:"+marks);
		
		
	}
	public static void main(String[] args) {
		Student1 s1= new Student1();
		s1.setDetails(110, "rahul", 79.5f);
		s1.displayDetails();
		
		
		
			
			
			
			

	}

}
