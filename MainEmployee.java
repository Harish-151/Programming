package com.oops;

//constructor overloading by defining the order of parameters
class Employee{
	int id;
	String name;
	double sal;
	
	Employee(int id,String name,double sal){
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	Employee(double sal,int id,String name){
		this.sal=sal;
		this.id=id;
		this.name=name;
	}
	Employee(double sal,String name,int id){
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	
	
	void EmployeeInfo() {
		System.out.println("Employee id is : "+id );
		System.out.println("Employee name is : "+name);
		System.out.println("Employee loc is : "+sal);
	}
}

public class MainEmployee {

	public static void main(String[] args) {
	Employee e1=new Employee(12000.00,"Abhi",101);
	e1.EmployeeInfo();
	System.out.println("---------------------------");
	
	Employee e2=new Employee(102,"Rahul",45000.75);
	e2.EmployeeInfo();
	System.out.println("------------------------------");
	
	Employee e3=new Employee(8520.12,"Swamy",103);
	e3.EmployeeInfo();
	}

}
