package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class ReverseArray {
    /*
     * static void reverse(int[] arr, int start, int end) {
     * while (start < end) {
     * int temp = arr[start];
     * arr[start] = arr[end];
     * arr[end] = temp;
     * start++;
     * end--;
     * 
     * }
     * 
     * }
     * 
     * static void rotateByK(int[] arr, int k) {
     * int d = k % arr.length;
     * reverse(arr, 0, d - 1);
     * reverse(arr, d, arr.length - 1);
     * reverse(arr, 0, arr.length - 1);
     * 
     * }
     */

    static void reverseArray(int[] arr, int start, int end) {
        // start = 0;
        // end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;

        }
    }

    static void reverseByK(int[] arr, int k) {
        int d = k % arr.length;
        reverseArray(arr, 0, d - 1);
        reverseArray(arr, d, arr.length - 1);
        reverseArray(arr, 0, arr.length - 1);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rotate by");
        int k = sc.nextInt();
        System.out.println("enter array length ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        reverseByK(arr, k);
        // System.out.println("anwer " + rotateByK(arr, k));
        System.out.println("answer");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
