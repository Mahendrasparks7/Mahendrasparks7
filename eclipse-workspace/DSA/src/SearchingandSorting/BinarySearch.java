package SearchingandSorting;

public class BinarySearch {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50,60,70,80,90};
		int start=0;
		int end=a.length-1;
		int target=80;
		boolean status=false;
		while(start<=end) {
			int mid=(start+end)/2;
			if(a[mid]==target) {
				status=true;
			}
			else if(target>a[mid]) {
					start=mid+1;
					
			}
			else {
				end=mid-1;
			}
		}
		if(status) {
			System.out.println("number present");
		}
		else {
			System.out.println("number not present");
		}
	}

}
