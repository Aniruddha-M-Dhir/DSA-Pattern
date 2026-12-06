package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class LeftRotateByOne {
    static void rotateArrayByOne(int[] nums) {
        /*
         * int temp = nums[0];
         * for (int i = 0; i < nums.length - 1; i++) {
         * nums[i] = nums[i + 1];
         * }
         * nums[nums.length - 1] = temp;
         */

        int temp = nums[0];
        for (int i = 0; i < nums.length - 1; i++) {
            nums[i] = nums[i + 1];

        }
        nums[nums.length - 1] = temp;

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
        rotateArrayByOne(arr);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }

}
