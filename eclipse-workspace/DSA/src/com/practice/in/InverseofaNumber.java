package com.practice.in;

import java.util.Scanner;

public class InverseofaNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");//426135
		int n=sc.nextInt();
		
		int inverse=0;
		int originalplace=1;
		while(n>0) {
			int originaldigit=n%10;
			int inverteddigit = originalplace;
			int invertedplace=originaldigit;
			inverse= inverse+inverteddigit*(int)Math.pow(10, invertedplace-1);
			n/=10;
			originalplace++;
		}
		System.out.println(inverse);
	}
}
