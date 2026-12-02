package Palantirdsa.recursion;

import java.util.Scanner;

/**
 * productofN
 */
public class productofN {

    static int product = 1;

    static int productofN(int n) {
        if (n == 0) {
            return 1;
            // System.out.println(product);

        }

        return n * productofN(n - 1);

        // product = product * i;
        // productofN(i + 1, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value of n");
        int n = sc.nextInt();

        productofN(n);
    }
}