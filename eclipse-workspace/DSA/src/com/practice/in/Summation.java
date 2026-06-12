package com.practice.in;

import java.util.Iterator;

public class Summation {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50,60};
		int sum=0;
		int avg=0;
	
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
			
			 avg=sum/6;
		}
		System.out.println(sum);
		System.out.println(avg);

	}

}
