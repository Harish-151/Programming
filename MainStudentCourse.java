package com.oops;

class Student12{
	int id;
	String name;
	Course course;
	
	Student12(int id,String name,Course course){
		this.id=id;
		this.name=name;
		this.course=course;
	}
	void DisplayStudent() {
		System.out.println("Student id is : "+this.id);
		System.out.println("Student name is : "+this.name);
		course.DisplayCourse();
	}
}

class Course{
	int Cid;
	String Cname;
	double price;
	
	Course(int Cid,String Cname,double price){
		this.Cid=Cid;
		this.Cname=Cname;
		this.price=price;
	}
	void DisplayCourse() {
		System.out.println("course id is : "+this.Cid);
		System.out.println("course name is : "+this.Cname);
		System.out.println("course price is : "+this.price);
	}
}

public class MainStudentCourse {
	public static void main(String[] args) {
		
		Course c1=new Course(111,"FED",25000.75);
		c1.DisplayCourse();
		System.out.println("__________________");
		
		Student12 s1=new Student12(999,"harish",c1);
		s1.DisplayStudent();
		System.out.println("__________________");
		
		Student12 s2=new Student12(888,"Ramesh",c1);
		s2.DisplayStudent();
	}
}