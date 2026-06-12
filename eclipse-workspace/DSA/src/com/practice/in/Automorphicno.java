package com.practice.in;
import java.util.Scanner;

public class Automorphicno {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    void automorphic() {
        int square = n * n;
        int temp = n;
        int divisor = 1;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }
        int lastDigits = square % divisor;

        if (lastDigits == n) {
            System.out.println(n + " is an Automorphic number");
        } else {
            System.out.println(n + " is NOT an Automorphic number");
        }
    }

    public static void main(String[] args) {
        Automorphicno a = new Automorphicno();
        a.automorphic();
    }
}
