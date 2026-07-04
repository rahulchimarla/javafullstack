package com.arrays;
//Q) WAP to print 10 student ages using arrays..? 

public class TestArr1 {

	public static void main(String[] args) {
	System.out.println("Main Method Started");
	int age[]=new int[10];
	System.out.println(age);//address of the array onbject[I@2b2fa4f7
	 age[0]=21;
	 age[1]=22;
	 age[2]=20;
	 age[3]=22;
	 age[4]=23;
	 age[5]=23;
	 age[6]=24;
	 age[7]=26;
	for(int i=0;i<age.length;i++) {
		System.out.println(age[i]);
		
	}
	
	}

}
