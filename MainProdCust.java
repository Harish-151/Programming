package com.oops;

class Product{
	int Pid;
	String Pname;
	double Pprice;
	
	Product(int Pid,String Pname,double Pprice){
		this.Pid=Pid;
		this.Pname=Pname;
		this.Pprice=Pprice;
	}
	void productInfo() {
		System.out.println("product id is "+Pid);
		System.out.println("product name is "+Pname);
		System.out.println("product price is "+Pprice);
	}
}

class Customer{
	int Cid;
	String Cname;
	long mobNo;
	
	Customer(int Cid,String Cname,long mobNo){
		this.Cid=Cid;
		this.Cname=Cname;
		this.mobNo=mobNo;
	}
	void customerInfo() {
		System.out.println("Customer id is "+Cid);
		System.out.println("Customer name is "+Cname);
		System.out.println("Customer mobNo is "+mobNo);
	}
}

public class MainProdCust {

	public static void main(String[] args) {
	
		Product p1=new Product(123,"ABC",200.00);
		p1.productInfo();
		Product p2=new Product(124,"XYZ",470.75);
		p2.productInfo();
		
		System.out.println("-----------------------");
		
		Customer c1=new Customer(111,"Harish",1234567890l);
		c1.customerInfo();
		Customer c2=new Customer(222,"vinay",9876543210l);
		c2.customerInfo();

	}

}
