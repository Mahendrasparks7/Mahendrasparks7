package com.practice;

public class ReverseaString {

	public class ReverseWord {
	    public static void main(String[] args) {
	        String str = "Hello ram";
	        String arr[] = str.split(" ");
	        String res = "";

	        for (int i = 0; i < arr.length; i++) { 
	            String s = "";
	            for (int j = arr[i].length() - 1; j >= 0; j--) { 
	                s = s + arr[i].charAt(j);
	            }
	            res = res + s + " "; 
	        }

	        System.out.println(res);
	    }
	}
}
