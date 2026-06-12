package SearchingandSorting;

public class Cyclesort {
static void swap(int a[],int b[]) {
	for (int i = 0; i < a.length; i++) {
		for (int k = 0; k < a.length; k++) {
				int temp=a[i];
				a[i]=a[k];
				a[k]=temp;
		}
		
	}
}
	public static void main(String[] args) {
		int a[]= {4,0,2,1};
		int b[]=new int[4];
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				b[j]=a[i];
				if(a[i]==i) {
					continue;
				}
				else {
					swap(a[i],b[j]);
				}
			}
			
		}

	

	}

}
