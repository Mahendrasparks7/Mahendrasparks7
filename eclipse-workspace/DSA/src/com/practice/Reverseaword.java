package com.practice;

public class Reverseaword {

	public static void main(String[] args) {
		String s= "hi hello ram";
		        char[] arr = s.toCharArray();
		        int start = 0;

		        for (int end = 0; end <= arr.length; end++) {
		          
		            if (end == arr.length || arr[end] == ' ') {
		                reverse(arr, start, end - 1);
		                start = end + 1; 
		            }
		        }

		       System.out.println(new String(arr)); 
		    }

		    // Helper function to reverse characters
		    private static void reverse(char[] arr, int left, int right) {
		        while (left < right) {
		            char temp = arr[left];
		            arr[left] = arr[right];
		            arr[right] = temp;
		            left++;
		            right--;
		        }
		    

	}

}

