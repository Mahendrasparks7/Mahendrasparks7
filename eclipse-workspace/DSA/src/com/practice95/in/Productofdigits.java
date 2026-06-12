package com.practice95.in;

public class Productofdigits {
public static void main(String[] args) {
	int n=1221;
	int pro=1;
	while(n>0) {
		int digit=n%10;
		pro*=digit;
		n/=10;
	}
	System.out.println(pro);
}
}
