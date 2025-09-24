package com.oops;
class Calculator {
	int v1;
	int v2;
	
	Calculator(int v1,int v2){
		this.v1=v1;
		this.v2=v2;
	}
	
	void displayInfo() {
		System.out.println("the sum is "+(v1+v2));
		System.out.println("Difference is: "+(v1-v2));
		System.out.println("Product is: "+(v1*v2));
		System.out.println("Quotient is: "+(v1/v2));
		System.out.println("Remainder is: "+(v1%v2));
	}
//	int add() {
//		return v1+v2;
//	}
//	int sub() {
//		return v1-v2;
//	}
//	int prod() {
//		return v1*v2;
//	}
//	int div() {
//		return v1/v2;
//	}
//	int rem() {
//		return v1%v2;
//	}
}
public class MainCalculator {

	public static void main(String[] args) {
	Calculator c1=new Calculator(45,5);
	c1.displayInfo();
	
//	System.out.println("Sum is: "+c1.add());
//	System.out.println("Difference is: "+c1.sub());
//	System.out.println("Product is: "+c1.prod());
//	System.out.println("Quotient is: "+c1.div());
//	System.out.println("Remainder is: "+c1.rem());
	
	System.out.println("----------------------");
	
	Calculator c2=new Calculator(25,3);
	c2.displayInfo();

//	System.out.println("Sum is: "+c2.add());
//	System.out.println("Difference is: "+c2.sub());
//	System.out.println("Product is: "+c2.prod());
//	System.out.println("Quotient is: "+c2.div());
//	System.out.println("Remainder is: "+c2.rem());
//	}

	}
}
