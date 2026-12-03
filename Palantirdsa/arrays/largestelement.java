package Palantirdsa.arrays;

import java.util.Scanner;

//find the largest eleement in array

public class largestelement {
    static int largestE(int arr[], int n) {
        int largest = arr[0];
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > largest) {
                largest = arr[i];

            }

        }
        return largest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        int answer = largestE(arr, n);
        System.out.println(answer);
    }
}
