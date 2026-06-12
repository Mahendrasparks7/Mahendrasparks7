package com.practice;

public class Countvowelandconsonants {

	public static void main(String[] args) {
		String str="Navinder";
		int v=0;
		int c=0;
		for(int i=0;i<str.length();i++) {
		char ch= Character.toUpperCase(str.charAt(i));
		if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
			System.out.println(ch+ "vowels");
		}
		else {
			System.out.println(ch+ "consonants");
		}
		}
		}

}
