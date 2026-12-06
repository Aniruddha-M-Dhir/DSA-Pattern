package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

import java.util.Scanner;

public class MoveZeroes {
    /*
     * static void moveZeroes(int[] nums) {
     * int j = -1;
     * for (int i = 0; i < nums.length; i++) {
     * if (nums[i] == 0) {
     * j = i;
     * break;
     * }
     * }
     * for (int i = j + 1; i < nums.length; i++) {
     * if (nums[i] != 0) {
     * int temp = nums[j];
     * nums[j] = nums[i];
     * nums[i] = temp;
     * j++;
     * 
     * }
     * }
     * 
     * }
     */

    static void moveZeroes(int[] nums) {

        /*
         * int j = -1;
         * for (int i = 0; i < nums.length; i++) {
         * if (nums[i] == 0) {
         * j = i;
         * break;
         * }
         * }
         * for (int i = j + 1; i < nums.length; i++) {
         * if (nums[j] == 0 && nums[i] != 0) {
         * int temp = nums[j];
         * nums[j] = nums[i];
         * nums[i] = temp;
         * i++;
         * j++;
         * } else {
         * i++;
         * }
         * 
         * }
         */

        int j = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                j = i;
                break;
            }
        }
        for (int i = j + 1; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }

        }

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
        moveZeroes(arr);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }
}
