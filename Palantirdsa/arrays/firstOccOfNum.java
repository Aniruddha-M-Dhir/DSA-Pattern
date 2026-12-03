package Palantirdsa.arrays;

import java.util.Scanner;

public class firstOccOfNum {
    static int firstOccurence(int arr[], int n, int d) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == d) {
                return i;
            }

        }
        return -1;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();
        System.out.println("enter d rotation");
        int d = sc.nextInt();
        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int answer = firstOccurence(arr, n, d);
        System.out.println("answer" + answer);

    }

}
