package com.defaultconstructor;

public class Student {
	int sid;
	String sname;
	Student(){
		System.out.println("defalut constructor");
	}
	void show() {
		System.out.println("Student Name:"+sname);
		System.out.println("Student ID:"+sid);
	}

	public static void main(String[] args) {
		Student s=new Student();
		s.show();
	}

}
