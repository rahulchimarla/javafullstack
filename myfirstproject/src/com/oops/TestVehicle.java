package com.oops;

public class TestVehicle {

	public static void main(String[] args) {
		VehicleRegistration v=new VehicleRegistration();
			v.setVehicleNumber("TG26CH2026");
			v.setVehicleType("LAMBO");
			v.setOwnerDetails("PRABHAS");
			System.out.println(v.getVehicleNumber());
			System.out.println(v.getVehicleType());
			System.out.println(v.getOwnerDetails());
			
			System.out.println(".................");
			VehicleRegistration v1=new VehicleRegistration();
			v1.setVehicleNumber("TG26RR2026");
			v1.setVehicleType("BMW");
			v1.setOwnerDetails("RAM");
			System.out.println(v1.getVehicleNumber());
			System.out.println(v1.getVehicleType());
			System.out.println(v1.getOwnerDetails());
	}

}
