package com.practice;

public class Uppercase {

	public static void main(String[] args) {
		String str="java";
		String upr="";
		for(int i=0;i<str.length();i++) {
			upr+=(char)(str.charAt(i)-32);
		}
       System.out.println(upr);
	}

}
