package com.oops;

class Operations{
	int n;
	
	//sum of digits
    int sumOfDigits() {
    int sum=0,temp=n;
	do {
		int d=n%10;
		sum=sum+d;
		temp=temp/10;
	}while(temp!=0);
		return sum;
	}
	
	//count how many digits
	public int countDigits() {
	int count=0,temp=n;
	do {
		temp=temp/10;
		count++;
	}while(temp!=0);
	return count;
  }
	
	//average of numbers
	double avgDigits() {
		return 0;
			}
	//product of number
	int productDigits() {
		return 0;
		
	}
	
	//biggest digit
	int bigDigit() {
		int big=-9,temp=n;
		do {
			int d=temp%10;
			if(d>big)
				big=d;
			temp=temp/10;
		}while(temp!=0);
		return big;
	}
	
	//smallest digit
	int smallDigit() {
		int small=9,temp=n;
		do {
			int d=temp%10;
			if(d<small)
				small=d;
			temp=temp/10;
		}while(temp!=0);
		return small;
	}
}

public class MainOperations {

	public static void main(String[] args) {
	Operations op=new Operations();
	op.n=4567;
	
	System.out.println("sum of digit is : "+op.sumOfDigits());
	System.out.println("no of digits: "+op.countDigits());
	System.out.println("avg of digits: "+op.avgDigits());
	System.out.println("product of digits: "+op.productDigits());
	System.out.println("biggest is: "+op.bigDigit());
	System.out.println("smallest is: "+op.smallDigit());
	}
}
