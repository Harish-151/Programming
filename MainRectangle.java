package com.oops;

class Rectangle{
	int a;
	int b;
	
	void rectangleInfo() {
		System.out.println("a = "+a + " b = "+b);
		System.out.println("Area of rectangle is "+ a*b);
		System.out.println("perimeter of rectangle is "+ 2*(a+b));
	}
}

public class MainRectangle {

	public static void main(String[] args) {
	Rectangle r1=new Rectangle();
	r1.a=25;
	r1.b=20;
	r1.rectangleInfo();
	System.out.println("------------------------");
	
	Rectangle r2=new Rectangle();
	r2.a=5;
	r2.b=2;
	r2.rectangleInfo();
	System.out.println("------------------------");
	
	Rectangle r3=new Rectangle();
	r3.a=54;
	r3.b=21;
	r3.rectangleInfo();
	
	}

}
