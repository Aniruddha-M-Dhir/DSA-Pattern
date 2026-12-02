package Palantirdsa.sorting;

import java.util.*;

public class bubbleSort {
    static void bubbleSorted(int arr[], int n) {
        for (int i = n - 1; i >= 1; i--) {
            // int current = i;
            for (int j = 0; j <= i - 1; j++) {
                if (arr[j] >= arr[j + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num eleemnts");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        bubbleSorted(arr, n);
        System.out.println("sorted");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i] + " ");
        }

    }

}
