package com.practice.in;

public class Gcdlcm {
			public static void main(String[] args) {
				int a=12;
				int b=18;
				int gcd=gcd(a,b);
				if(gcd==1) {
					System.out.println("It is co prime");
				} else {
					System.out.println("It is not a co prime");
				}
				System.out.println(gcd);
				System.out.println((a*b)/gcd);
				

			}
			private static int gcd(int a,int b) {
				while(b!=0) {
					int rem=a%b;
					a=b;
					b=rem;
				}
				return a;
			}
		

	}


