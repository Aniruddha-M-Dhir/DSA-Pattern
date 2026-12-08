package Palantirdsa.a2Zstriver.Revision;

import java.util.Scanner;

public class LeftRot8K {
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }

    static void rotateByK(int[] arr, int k) {
        int d = k % arr.length;
        reverse(arr, 0, d - 1);
        reverse(arr, d, arr.length - 1);
        reverse(arr, 0, arr.length - 1);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int in = sc.nextInt();
        System.out.println("enter rotate by");
        int k = sc.nextInt();
        int[] arr = new int[in];
        System.out.println("enter elements of array");

        for (int i = 0; i < in; i++) {
            arr[i] = sc.nextInt();

        }
        rotateByK(arr, k);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }

}
