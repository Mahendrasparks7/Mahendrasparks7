package com.practice.in;
import java.util.Scanner;
import java.util.Arrays;
public class ArraysExample {
      static void Arrayfunction(){
    	  int[] arr =new int[5];
  		Scanner sc =new Scanner(System.in);
  		for(int i=0;i<arr.length;i++) {
  			arr[i]=sc.nextInt();
  			int[] b =Arrays.copyOf(arr,3);
  		}
  		
      }
	public static void main(String[] args) {
		
		Arrayfunction();

	}

}
