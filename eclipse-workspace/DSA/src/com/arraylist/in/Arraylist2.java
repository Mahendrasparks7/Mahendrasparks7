package com.arraylist.in;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;
public class Arraylist2 {
	public static void main(String[] args) {
		  ArrayList<Integer> list=new ArrayList<>(10 );
		  list.add(10);
		  list.add(220);
		  list.add(220);
		  list.add(300);
		  list.add(320);
		  list.add(400);
		  System.out.println(list);
		  System.out.println(list.get(2));
		  System.out.println(list.get(1));
		  System.out.println(list.contains(220));
		  list.set(0, 99);
		  list.remove(2); 
		  list.replaceAll(n -> n*2);
		  System.out.println(list);
		  System.out.println(list.get(1));
		  for(int i=0;i<5;i++) {
			  System.out.println(list.get(i));
		  }
		
		
		  
	}
  
  
    
    
    
}
