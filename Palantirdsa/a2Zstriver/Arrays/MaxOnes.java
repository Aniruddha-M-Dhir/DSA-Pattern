package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

public class MaxOnes {
    static int findMaxConsecutiveOnes(int[] nums) {
        /*
         * int counter = 0;
         * int largestCounter = 0;
         * for (int i = 0; i < nums.length; i++) {
         * if (nums[i] == 1) {
         * counter++;
         * if (counter > largestCounter) {
         * largestCounter = counter;
         * 
         * }
         * 
         * } else if (nums[i] != 1) {
         * counter = 0;
         * }
         * }
         * return largestCounter;
         */

        /*
         * int counter = 0;
         * int maxCount = 0;
         * for (int i = 0; i < nums.length; i++) {
         * if (nums[i] == 1) {
         * counter++;
         * if (counter > maxCount) {
         * maxCount = counter;
         * }
         * 
         * } else if (nums[i] == 0) {
         * counter = 0;
         * }
         * 
         * }
         * return maxCount;
         */

        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
                if (count > maxCount) {
                    maxCount = count;
                }
            } else {
                count = 0;
            }

        }
        return maxCount;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();

        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int answer = findMaxConsecutiveOnes(arr);
        System.out.println("answer" + answer);

    }

}
