package com.practice.in;

public class LCM {

	public static void main(String[] args) {
		int a=12;
		int b=18;
		int rem=a%b;
		while(b!=0) {
		a=b;
		b=rem;
		}
		System.out.println(a);
	}

}
