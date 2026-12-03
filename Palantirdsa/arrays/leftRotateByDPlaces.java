package Palantirdsa.arrays;

import java.util.Scanner;

public class leftRotateByDPlaces {
    static void rotatedByD(int arr[], int n, int d) {
        int temp=0;
        for(int j = 0;j<=d;j++){
            arr[temp] = arr[j];
        }
        for (int i = 0; i < n - d; i++) {
            arr[i] = arr[i + d];

        }
        for()
        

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
        rotatedByD(arr, n, d);
        System.out.println("answer");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i] + " ");
        }

    }

}
