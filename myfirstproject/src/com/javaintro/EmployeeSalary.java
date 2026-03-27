package com.javaintro;

public class EmployeeSalary {

	public static void main(String[] args) {
			String employeeName="Rahul";
			int emId=110;
			int salary=5000;
			double pf=salary*0.03;
			double gst=salary*0.07;
			double da=salary*0.05;
			double netSalary=salary+da-pf-gst;
			double annualSalary=12*netSalary;
			System.out.println("employeeName:"+employeeName);
			System.out.println("emId:"+emId);
			System.out.println("netsalary :"+netSalary);
			System.out.println("annual salary :"+annualSalary);
			
			 
			
	}

}
