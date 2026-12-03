package Palantirdsa.arrays;

import java.util.Scanner;

// left rotate the array by one place. basically first element goes to the last 
public class leftRotateByOne {
    public static void leftRotated(int arr[], int n) {
        int temp = arr[0];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[n - 1] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int in = sc.nextInt();
        int[] arr = new int[in];
        System.out.println("enter elements of array");
        for (int i = 0; i < in; i++) {
            arr[i] = sc.nextInt();

        }
        leftRotated(arr, in);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }

}
