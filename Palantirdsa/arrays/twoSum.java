package Palantirdsa.arrays;

import java.util.*;

public class twoSum {
    static boolean twoSum(int[] arr, int n, int target) {
        Arrays.sort(arr);
        int i = 0;
        int j = n - 1;
        while (i < j) {
            int sum = arr[i] + arr[j];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                i++;
            } else {
                j--;

            }

        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();
        System.out.println("enter d rotation");
        int d = sc.nextInt();
        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean answer = twoSum(arr, n, d);
        System.out.println("answer" + answer);

    }

}
