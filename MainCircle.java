package com.oops;
class Circle{
	final static double pi=3.143;
	double radius;
	
	Circle(double radius){
		this.radius=radius;
	}
	
	void circleInfo() {
		System.out.println("radius is "+ radius);
		System.out.println("area is "+ 3.14*radius*radius);
		System.out.println("circumference is "+2*3.143*radius);
	}
}

public class MainCircle {

	public static void main(String[] args) {
	Circle c1=new Circle(7.8);
	Circle c2=new Circle(3.8);
	
	c1.circleInfo();
	System.out.println("-----------------------------------");
	c2.circleInfo();
	}
}
