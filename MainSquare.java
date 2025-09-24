package com.oops;

class Square{
	int area;
	
	void SquareInfo() {
		System.out.println("Area is "+area);
		System.out.println("Area of square is "+ area*area);
		System.out.println("perimeter of square is "+ 4*area);
	}
}

public class MainSquare {

	public static void main(String[] args) {
	Square s1=new Square();
	s1.area=5;
	s1.SquareInfo();
	System.out.println("--------------------------");
	
	Square s2=new Square();
	s2.area=15;
	s2.SquareInfo();
	System.out.println("--------------------------");

	Square s3=new Square();
	s3.area=20;
	s3.SquareInfo();
	}

}
