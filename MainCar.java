package com.oops;
class Car{
	String name;
	int model;
	String color;
	
	void carInfo(){
		System.out.println("car name is "+name);
		System.out.println("car model is "+model);
		System.out.println("car color is "+color);
	}
}

public class MainCar {

	public static void main(String[] args) {
	Car c1=new Car();
	c1.name="INNOVA CRYSTA";
	c1.model=2018;
	c1.color="white";
	c1.carInfo();
	System.out.println("-----------------------");
	
	Car c2=new Car();
	c2.name="BMW";
	c2.model=2020;
	c2.color="white";
	c2.carInfo();
	System.out.println("-----------------------");
	
	Car c3=new Car();
	c3.name="DESIRE";
	c3.model=2018;
	c3.color="Grey";
	c3.carInfo();

	}

}
