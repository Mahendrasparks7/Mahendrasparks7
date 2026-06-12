package com.practice;

public class Palindrometime {
	public static boolean Poli(String str) {
		int left=0;
		int right=str.length()-1;
		while(left<=right) {
			if(str.charAt(left)!=str.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}return true;
	}

public static void main(String[] args) {
	if(Poli("madam")) {
		System.out.println("true");
	}
	else {
		System.out.println("false");
	}
}
}
