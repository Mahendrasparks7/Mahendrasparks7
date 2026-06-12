package com.practice;

public class Array {

	public static void main(String[] args) {
		int[] arr=new int[5];
		int i=0;
		int sum=0;
		while(i<arr.length) {
			sum+=arr[i];
			System.out.println(sum);
		}
	}

}
