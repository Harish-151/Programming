package com.oops;

class Book{
	String name;
	int noOfPages;
	double price;
	
	Book(String name,int noOfpages,double price){
		this.name = name;
		this.noOfPages = noOfPages;
		this.price=price;
	}
	
	void BookDisplay() {
		System.out.println("Book name is "+name);
		System.out.println("Book noOfPages "+noOfPages);
		System.out.println("Book price "+price);
	}
}

public class MainBook {

	public static void main(String[] args) {
		Book b1=new Book("DSA",50,500.75);
		b1.BookDisplay();
//		b1.name="Prog DSA";
//		b1.noOfPages=50;
//		b1.price=500.75;
		System.out.println("-----------------------");

		Book b2=new Book("Java",150,700.50);
		b2.BookDisplay();
//		b2.name="Java";
//		b2.noOfPages=150;
//		b2.price=700.75;
		System.out.println("-----------------------");

		Book b3=new Book("SQl",450,400.75);
		b3.BookDisplay();
//		b3.name="Sql";
//		b3.noOfPages=450;
//		b3.price=400.75;

//		System.out.println("Book1 info");
//		System.out.println(b1.name+ " , "+b1.noOfPages+" , "+b1.price);
//		System.out.println("----------------------------------");
//		
//		System.out.println("Book2 info");
//		System.out.println(b2.name+ " , "+b2.noOfPages+" , "+b2.price);
//		System.out.println("----------------------------------");
//
//		System.out.println("Book3 info");
//		System.out.println(b3.name+ " , "+b3.noOfPages+" , "+b3.price);
	}
}
