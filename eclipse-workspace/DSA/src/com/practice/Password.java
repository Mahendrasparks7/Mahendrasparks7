package com.practice;

import java.util.Scanner;

public class Password {

	public static void main(String[] args) {
		    Scanner sc=new Scanner(System.in);
		    String Password =sc.next();
		    boolean special =false;
		    boolean upper=false;
		    boolean lower=false;
		    boolean numbers=false;
		    for(int i=0;i<Password.length();i++){
		         char ch=Password.charAt(i);
		         if(Character.isUpperCase( ch)){
		       
		             upper=true;
		             
		         }
		         else if(  Character.isLowerCase(ch)){
		             lower=true;
		         }
		         else if(Character.isDigit(ch)){
		           numbers=true;
		         }
		         else {
		        	 special=true;
		         }
		    }
		         if(!upper) {
		        	 System.out.println("missing Upper");
		         }
		         if(!lower) {
		        	 System.out.println("Missing lower");
		         }
		         if(!numbers) {
		        	 System.out.println("Missing numbers");
		         }
		         if(!special) {
		        	 System.out.println("Missing special");
		         }
		         if(!upper||!lower||!numbers||!special) {
		        	 System.out.println("misiing type of expression");
		         }
		         else if(upper&&lower&&numbers&&special){
		        	 System.out.println("pass");
		         }	         
		         
		    }
		   
		    }
		



