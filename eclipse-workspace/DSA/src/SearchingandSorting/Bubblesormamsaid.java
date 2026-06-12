package SearchingandSorting;

import java.util.Arrays;

public class Bubblesormamsaid {

	public static void main(String[] args) {
		int a[]= {10,30,20,303,3092,200};
		int count=0;
		for (int i = 0; i < a.length; i++) {
			count++;
			for(int j=0;j<a.length-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
			
		}
		System.out.println(Arrays.toString(a));
		System.out.println(count);
	}

}
