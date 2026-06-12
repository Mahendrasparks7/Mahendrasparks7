package SearchingandSorting;

import java.util.Arrays;

public class Bubblesortreducingiterations {

	public static void main(String[] args) {
		int a[]= {10,20,3040,40,505,40};
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length-i-1; j++) {
				if(a[i]>a[j+1]) {
					int temp=a[j];
					    a[j]=a[j+1];
					    a[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
	}

}
