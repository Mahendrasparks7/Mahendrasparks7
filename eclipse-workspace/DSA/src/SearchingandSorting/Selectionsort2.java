package SearchingandSorting;

public class Selectionsort2 {

	public static void main(String[] args) {
		int a[]= {10,20,304,3993,38992};
	 
		for (int i = 0; i < a.length; i++) {
			int minindex=1;
			for (int j = i+1; j < a.length-1; j++) {
				if(a[minindex]>a[j]) {
					minindex=j;
				}
			}
		}

	}

}
