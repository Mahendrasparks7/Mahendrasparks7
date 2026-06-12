package com.practice.in;

public class Printextractdigits {
public static void main(String[] args) {
	int a=542;
	int temp=a;
	int c=0;
	while(temp>0) {
		c++;
		temp/=10;
	}
	while(c>0) {
		System.out.println(a/(int)Math.pow(10, c-1));
		
	}
	
}
}
