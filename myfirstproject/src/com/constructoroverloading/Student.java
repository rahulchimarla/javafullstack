package com.constructoroverloading;

public class Student {
	String sname;
	int sid;
	Student(){
		sname="default";
		sid=0;
		
	}
	Student(int id){
		sid=id;
		sname="unknown";
	}
	Student(int id,String name){
		sid=id;
		sname=name;
	}
	 void display() {
	        System.out.println("ID: " + sid + " Name: " + sname);
	    }
	public static void main(String[] args) {
		Student s1 = new Student();
        Student s2 = new Student(101);
        Student s3 = new Student(102, "Rahul");

        s1.display();
        s2.display();
        s3.display();

	}

}
