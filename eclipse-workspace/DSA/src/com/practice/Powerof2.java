package com.practice;

import java.util.Scanner;

public class Powerof2 {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter a number: ");
		        int n = sc.nextInt();

		        if (n <= 0) {
		            System.out.println("Not a power of 2");
		            return;
		        }

		        while (n % 2 == 0) {
		            n = n / 2;
		        }

		        if (n == 1) {
		            System.out.println("Power of 2");
		        } else {
		            System.out.println("Not a power of 2");
		        }
		    }
	

	}

