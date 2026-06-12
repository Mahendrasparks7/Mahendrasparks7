package SearchingandSorting;

import java.util.Arrays;

public class BubbleSort {

	
	public static void main(String[] args) {
		int a[]= {10,30,303,330,3030};
		bubble(a);
		System.out.println(Arrays.toString(a));

	}
	static void bubble(int []a) {
		boolean swapped;
		for (int i = 0; i < a.length; i++) {
			  swapped=false;
			for (int j = 1; j < a.length-i; j++) {
				if(a[j]<a[j-1]) {
					int temp=a[i];
					a[j]=a[j-1];
					a[j-1]=temp;
					swapped=true;
				}
			}
			if(!swapped==true) {
				break;
			}
		}
	}

}
