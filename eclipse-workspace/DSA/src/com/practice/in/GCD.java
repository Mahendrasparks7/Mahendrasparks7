package com.practice.in;

import java.util.Iterator;

public class GCD {
   int gcd(int num1,int num2) {
	    num1=12;
	    num2=18;
		for(int i=1;i<=num1;i++) {
			if(num1%i==0) {
				return i;
			}
			
		}
		for(int i=1;i<=num2;i++) {
			if(num2%i==0) {
				return i;
			}
		}
			
   }
	public static void main(String[] args) {
		gcd(12,18)
			

	}

}
