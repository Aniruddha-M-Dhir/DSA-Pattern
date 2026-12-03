package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class LeftRotateByK {
    static void rotateArray(int[] nums, int k) {
        int rotateBy = k % (k * nums.length);
        for (int i = 0; i < nums.length - rotateBy; i++) {
            nums[i] = nums[i + rotateBy];
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int in = sc.nextInt();
        System.out.println("rotateby; ");
        int k = sc.nextInt();
        int[] arr = new int[in];
        System.out.println("enter elements of array");
        for (int i = 0; i < in; i++) {
            arr[i] = sc.nextInt();

        }
        rotateArray(arr, k);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }

}
