package com.vehicles.app;

import com.vehicles.Car;
import com.vehicles.parts.Engine;

public class CarApp {

	public static void main(String[] args) {
		Car obj=new Car();
		Engine obj1=new Engine();
		obj.setBrand("Honda");
		obj.setModel("TATA");
		obj.setPrice(200000.0);
		obj.showCarDetails();
		System.out.println("===========================");
		obj1.setEngineType("Hybrid");
		obj1.setHorsepower(125);
		obj1.showEngineDetails();

	}

}
