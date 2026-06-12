package com.practice.in;

import java.util.Iterator;

public class Occurance {

	public static void main(String[] args) {
		int a[]= {10,40,20,30,40,50,40,60};
		int target=30;
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==target) {
				count++;
			}
		}
		if(count==0) {
			System.out.println("not present");
		}	
		else {
			System.out.println(count);
		}
		

}
}
