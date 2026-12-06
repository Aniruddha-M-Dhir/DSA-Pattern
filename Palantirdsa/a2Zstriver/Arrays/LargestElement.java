package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

public class LargestElement {
    /*
     * static int largestElement(int[] nums) {
     * int largest = nums[0];
     * for (int i = 0; i < nums.length; i++) {
     * if (nums[i] > largest) {
     * largest = nums[i];
     * }
     * }
     * return largest;
     */

    static int largestElement(int[] arr) {
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }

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

        int answer = largestElement(arr);
        System.out.println("answer" + answer);

    }

}
