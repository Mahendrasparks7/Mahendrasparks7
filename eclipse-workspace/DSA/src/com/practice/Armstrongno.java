package com.practice;
public class Armstrongno {
    public static void Armstrongno(int start,int end) {
    	while(start<end) {
    		int n=start;
    		int count =0;
    		for(int i=n;i>0;i/=10) {
    			count++;
    		}
    		int sum=0;
    		while(n>0) {
    			int temp=n%10;
    			sum=sum+(int)Math.pow(temp,count);
    			n/=10;
    		}
    		if(start==sum) {
    			System.out.println(start);
    		}
    		start++;
    	}
    }
	public static void main(String[] args) {
		Armstrongno(100,2000);
	}

}
