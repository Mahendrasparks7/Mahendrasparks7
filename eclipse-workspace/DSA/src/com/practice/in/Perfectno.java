package com.practice.in;
import java.util.Scanner;

public class Perfectno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
      
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            int count=0;

            for (int j = 1; j < a[i]; j++) {
                if (a[i] % j == 0) {
                    sum += j;
                    count++;
                    
                }
            }

            if (sum == a[i]) {
                System.out.println(a[i] + " is a Perfect number");
                System.out.println(count);
               
            } else {
                System.out.println(a[i] + " is Not a Perfect number");
            }
        }
    }
}