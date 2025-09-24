package com.oops;

class Student {
	static int clgcode;
	String name;
	int age;
	float height;
	
	Student(int age,String name,float height){
		this.age=age;
		this.name=name;
		this.height=height;
	}
	
	void stdInfo() {
		System.out.println(clgcode+","+name+","+age+","+height);
	}
}

public class MainStudent {

	public static void main(String[] args) {
		Student.clgcode=143;
		Student s = new Student(23,"ABC",5.5f);
//		System.out.println("Student name is " + s.name);
//		System.out.println("Student age is " + s.age);
//		System.out.println("Student height is "+ s.height);
		s.stdInfo();
		System.out.println("-------------------------------------");
		
//		s.name="Harish";
//		s.age=21;
//		s.height=5.7f;
//		System.out.println("Student name is " + s.name);
//		System.out.println("Student age is " + s.age);
//		System.out.println("Student height is "+ s.height);
		s.stdInfo();
		System.out.println("-------------------------------------");
		
		Student s1=new Student(25,"ASD",5.5f);
		s1.name="Chetu";
		s1.age=20;
		s1.height=5.5f;
//		System.out.println("Student name is " + s1.name);
//		System.out.println("Student age is " + s1.age);
//		System.out.println("Student height is "+ s1.height);
		s1.stdInfo();
	}

}
