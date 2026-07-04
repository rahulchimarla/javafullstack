package com.noargconstructor;

public class Employee {
	String ename;
	double salary;
	Employee(){
		ename="Rahul";
		salary=25000.00;
		System.out.println("No arg constructor called");
	}

	public static void main(String[] args) {
		Employee e=new Employee();
		System.out.println("Name of the employee"+e.ename);
		System.out.println("Salary of the employee:"+e.salary);
		
	}

}
