package com.practice95.in;

public class swapfirstandlast {
	public static void main(String[] args) {
		int num=188;
		int c=0;
		int lastdigit=0;
		int temp=num;
		while(temp>0) {
			lastdigit=temp%10;
			temp/=10;
			c++;
		}
		int firstdigit=(int) (num/Math.pow(10,c));
		System.out.println(firstdigit);
		System.out.println(lastdigit);
	}
    
	}


