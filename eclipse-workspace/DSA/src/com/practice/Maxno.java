package com.practice;

import java.util.Arrays;
import java.util.Scanner;


public class Maxno {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array");
		int arr[]=new int[5];
		int second_max=0;
		int max_no=0;
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
      System.out.println(Arrays.toString(arr));
	  for(int j=0;j<arr.length;j++) {
		if(arr[j]>max_no) {
			max_no=arr[j];
			
		}
		
	  }
	  System.out.println("Maximun no"+ max_no);

}
}
