package com.defaultconstructor;

public class Employee {
	int emId;
	String emName;
	double salary;

	Employee() {
		System.out.println("defalut constructor");
	}

	void Show() {
		System.out.println("Employee ID" + emId);
		System.out.println("Employee Name" + emName);
		System.out.println("Employee salary" + salary);

	}

	public static void main(String[] args) {
		Employee e=new Employee();	
		e.Show();
	}

}
