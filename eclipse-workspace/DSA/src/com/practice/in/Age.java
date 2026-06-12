package com.practice.in;

public class Age {
 static age() {
	   int age=19;
		if(age>18) {
			System.out.println("eligible to vote");
			return ;
		}
      System.out.println("not eligible");
	}
   
	public static void main(String[] args) {
		age();
}
}
