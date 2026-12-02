package Palantirdsa.recursion;

import java.util.*;

/**
 * fibonacci n of the provided n using multiple recursion calls
 */
public class fibonacci {

    static int fibonacci(int n) {
        if (n <= 1) {
            return n;

        }
        int last = fibonacci(n - 1);
        int secondLast = fibonacci(n - 2);
        return last + secondLast;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num");
        int n = sc.nextInt();
        System.out.println(fibonacci(n));
        // fibonacci(n);
    }
}