package Palantirdsa.sorting;

import java.util.*;

public class selectionSort {
    static void selectionSort(int arr[], int n) {

        for (int i = 0; i < n - 2; i++) {
            int minimum = i;
            for (int j = i; j <= n - 1; j++) {
                if (arr[j] < arr[minimum]) {
                    minimum = j;
                }

            }
            int temp = arr[minimum];
            arr[minimum] = arr[i];
            arr[i] = temp;

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        System.out.println("enter array ints");

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        selectionSort(arr, n);
        System.out.println("print array");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i] + " ");
        }

    }

}
