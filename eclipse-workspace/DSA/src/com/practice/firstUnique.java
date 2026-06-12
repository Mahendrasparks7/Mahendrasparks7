package com.practice;
import java.util.Arrays;
import java.util.Scanner;

public class firstUnique {
	public static char Unique(String a) {
		boolean arr[]=new boolean[a.length()];
	
	System.out.println(Arrays.toString(arr));
	for(int i=0;i<a.length();i++) {
		if(arr[i]==true) {
			continue;
		}
	}
	int count=0;
	for(int i=0;i<a.length();i++) {
		for(int j=0;j<a.length();j++) {
			if(a.charAt(i)==a.charAt(j)) {
				count++;
			
		}
	} 
	if(count==1) {
		return a.charAt(i);
	}
	}
	return 0;
}

public static void main(String[] args) {
String a="banana";
System.out.println(Unique(a));
}
}
