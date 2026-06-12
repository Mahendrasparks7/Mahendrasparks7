package com.practice;

import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        int x = sc.nextInt();
		        if ((x & 1) == 0) {
		            System.out.println("Even");
		        } else {
		            System.out.println("Odd");
		        }
		    }
		

	}

