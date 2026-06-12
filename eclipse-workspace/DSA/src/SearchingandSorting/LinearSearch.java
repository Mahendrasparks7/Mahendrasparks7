package SearchingandSorting;

public class LinearSearch {

	public static void main(String[] args) {
		int a[]= {10,20,430,40,550,60};
		int target=40;
		boolean status=false;
		for (int i = 0; i < a.length; i++) {
			if(a[i]==target) {
				status=true;
				break;
			}
			
		}
		if(status==true) {
			System.out.println("found the number");
		}
		else {
			System.out.println("notfound");
		}

	}

}
