package com.arraylist.in;
import java.util.ArrayList;
import java.util.Scanner;
public class Multiarrays {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
	   ArrayList<ArrayList<Integer>>ma=new ArrayList<>();
	   for(int i=0;i<3;i++) {
		   ma.add(new ArrayList<>());
	   }
	   for(int i=0;i<3;i++) {
		   for(int j=0;j<3;j++) {
			   ma.get(i).add(sc.nextInt());
		   }
	   }
	   System.out.println(ma);
	}

}
