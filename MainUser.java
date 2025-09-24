package com.oops; 
class User{
	String fname;
	String lname;
	long phone;
	
	User(Facebook fb){
		
	}
	User(Google g){
		
	}
	User(String fname,String lname,long phone){
		this.fname=fname;
		this.lname=lname;
		this.phone=phone;
	}
	void DisplayInfo() {
		System.out.println("First name is "+fname);
		System.out.println("last name is "+lname);
		System.out.println("phone number is "+phone);
	}
}

public class MainUser {

	public static void main(String[] args) {
	User u1=new User("Anush","kumar",1234567890l);
	u1.DisplayInfo();
	
	Facebook fb=new Facebook("harish",123456);
	User u2=new User(fb);
	fb.fbDisplay();
	
	Google g=new Google();
	User u3=new User(g);
	}

}
class Facebook {
	String userName;
	int passWord;
	
	Facebook(String userName,int passWord){
		this.userName=userName;
		this.passWord=passWord;
	}
	void fbDisplay() {
		System.out.println("userName is "+userName);
		System.out.println("Password is "+passWord);
	}
}
class Google{
	
}
