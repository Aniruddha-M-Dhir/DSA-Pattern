package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

public class SecondLargest {
    static int secondLargestElement(int[] nums) {
        /*
         * int largest = nums[0];
         * int secondLargest = Integer.MIN_VALUE;
         * 
         * for (int i = 1; i < nums.length; i++) {
         * if (nums[i] > largest) {
         * secondLargest = largest;
         * largest = nums[i];
         * } else if (nums[i] > secondLargest && nums[i] < largest) {
         * secondLargest = nums[i];
         * }
         * 
         * }
         * if (secondLargest == Integer.MIN_VALUE) {
         * return -1;
         * }
         * return secondLargest;
         */

        /*
         * int largest = nums[0];
         * int secondLargest = Integer.MIN_VALUE;
         * for (int i = 0; i < nums.length; i++) {
         * if (nums[i] > largest) {
         * secondLargest = largest;
         * largest = nums[i];
         * } else if (nums[i] > secondLargest && nums[i] < largest) {
         * secondLargest = nums[i];
         * }
         * 
         * }
         * return secondLargest;
         */

        int largest = nums[0];
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];

            } else if (nums[i] > secondLargest && nums[i] < largest) {
                secondLargest = nums[i];
            }

        }
        return secondLargest;

    }

}