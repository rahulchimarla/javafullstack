package com.parameterisedconstructor;

public class Employee {
	String ename;
	int eid;
	double empsalary;

	Employee(String ename, int eid, double empsalary) {
		System.out.println("Parameterised constructor called");
		this.ename = ename;
		this.eid = eid;
		this.empsalary = empsalary;

	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Employee e = new Employee("Rahul", 110, 25000);
		System.out.println("Name of the employee:" + e.ename);
		System.out.println("ID of Employee:" + e.eid);
		System.out.println("Salary of the Employee" + e.empsalary);
		System.out.println("Main method ended");

	}

}
