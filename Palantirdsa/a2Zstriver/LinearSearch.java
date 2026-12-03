package Palantirdsa.a2Zstriver;

import java.util.*;

public class LinearSearch {
    static int linearSearch(int nums[], int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }

        }
        return -1;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();
        System.out.println("enter d rotation");
        int target = sc.nextInt();
        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int answer = linearSearch(arr, target);
        System.out.println("answer" + answer);

    }

}
