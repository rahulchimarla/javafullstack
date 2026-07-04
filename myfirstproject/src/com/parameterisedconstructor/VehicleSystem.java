package com.parameterisedconstructor;

class Vehicle {
	String brand;

	Vehicle(String brand) {
		this.brand = brand;
		System.out.println("Brand:" + brand);

	}
}
class Car extends Vehicle{
	double price;
	
	Car(String brand,double price){
		super(brand);
		this.price=price;
		System.out.println("Price:"+price);
		
	}
}
class ElectricCar extends Car{
	int battery;
	
	ElectricCar(String brand,double price,int battery){
		super(brand,price);
		this.battery=battery;
		System.out.println("Battery:"+battery);
		
	}
}

public class VehicleSystem {

	public static void main(String[] args) {
		ElectricCar ev=new ElectricCar("BYD",1250000,3);
	}
}
