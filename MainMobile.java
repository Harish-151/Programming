package com.oops;
class Mobile{
	String comName;
	String brand;
	double price;
	String color;
	
	Mobile(String comName, String brand,double price,String color){
		this.comName=comName;
		this.brand=brand;
		this.price=price;
		this.color=color;
	}
	void DispalyInfo() {
		System.out.println("Company name is "+comName);
		System.out.println("Company brand is "+brand);
		System.out.println("Company price is "+price);
		System.out.println("Company color is "+color);
	}
}
public class MainMobile {

	public static void main(String[] args) {
	Mobile m1 = new Mobile("Samsung","Galaxys24",120999.00,"Gray");
	m1.DispalyInfo();
	System.out.println("-------------------------------------");
	
	Mobile m2 = new Mobile("Apple","iPhone15",150999.75,"Blue");
	m2.DispalyInfo();
	System.out.println("-------------------------------------");
	
	Mobile m3 = new Mobile("motorola","edge50",24999.99,"black");
	m3.DispalyInfo();

	}

}
