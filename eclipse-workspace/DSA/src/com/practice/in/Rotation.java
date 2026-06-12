package com.practice.in;

public class Rotation {
  
	public static void main(String[] args) {
	     int num=123456;
	     int count=0;
	     int rotatednum=0;
	     while(num>0) {
		     int r=num%10;
		     int coeff=num/10;
		     count++;
		     rotatednum=(int) (r*Math.pow(10,count)+coeff);
	     }
	    
	     System.out.println(rotatednum);

	}

}
