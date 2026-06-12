package com.practice.in;

import java.util.Arrays;

public class Left_rotation {
	public static void leftrotation(int arr[],int k) {
		for(int j=0;j<k;j++) {
			int temp=arr[0];
			for(int i=1;i<arr.length;i++) {
				arr[i-1]=arr[i];
				}
			   arr[arr.length-1]=temp;
			}
		    System.out.println(Arrays.toString(arr));
	}

	public static void main(String[] args) {
	  int[]arr= {1,2,3,4,5};
	  leftrotation(arr,33);

	}

}
