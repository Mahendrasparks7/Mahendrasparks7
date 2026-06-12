package com.practice;

public class Palindrome {

	public static void main(String[] args) {
		  String s="madam";
	      String res="";
			       for(int i=0;i<s.length();i++){
			           res=s.charAt(i)+res;
			       }
			       if(s.equals(res)){
                System.out.println("palindrome");
	}
			       else {
			    	   System.out.println("not a palindrome");
			       }
}
}
