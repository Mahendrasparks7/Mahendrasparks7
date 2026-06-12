package com.practice.in;
import java.util.Arrays;
public class Leftrotation2 {
	public static void right_rotation(int[]arr,int k) {
		k=k%arr.length;
		int arr1[]=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			arr1[i]=arr[(i+k)%arr.length];
		}
		System.out.println(Arrays.toString(arr1));
	}
	public static void main(String[] args) {
	 right_rotation(arr1,2);
	}

}
