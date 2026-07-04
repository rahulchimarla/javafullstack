package com.oops;

public class Person {

	String name;
	int age;

	void displayDetails() {
		System.out.println("Name:" + name);
		System.out.println("age:" + age);
	}
}

	class Student extends Person {
	int rollNo;

	void displayStudentInfo() {
		System.out.println("rollNo:"+rollNo);
	}
	
	

	public static void main(String[] args) {
		Student s = new Student();
		s.name="Rahul";
		s.age=22;
		s.rollNo=110;
		s.displayDetails();
		s.displayStudentInfo();
		System.out.println("************");
		Student s1 = new Student();
		s1.name="Rahul ch";
		s1.age=23;
		s1.rollNo=4031;
		s1.displayDetails();
		s1.displayStudentInfo();
	}

}
