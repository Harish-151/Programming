package com.oops;

class Airthmetic{
	int v1;
	int v2;
	
	Airthmetic(int v1,int v2){
		this.v1=v1;
		this.v2=v2;
	}
	
	int add() {
		return v1+v2;
	}
	int sub() {
		return v1-v2;
	}
	int prod() {
		return v1*v2;
	}
	int div() {
		return v1/v2;
	}
	int rem() {
		return v1%v2;
	}
}

public class MainAithmetic {
	public static void main(String[] args) {
	Airthmetic art=new Airthmetic(7,3);
//	art.v1=7;
//	art.v2=3;

	System.out.println("sum is: "+ art.add());
	System.out.println("difference is: "+ art.sub());
	System.out.println("product is: "+ art.prod());
	System.out.println("quotient is: "+ art.div());
	System.out.println("remainder is: "+ art.rem());

	}

}
