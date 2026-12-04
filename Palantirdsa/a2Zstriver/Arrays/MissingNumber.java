package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class MissingNumber {
    static int missingNumber(int[] nums) {

        int currentSum = 0;
        int actualSum = (nums.length * (nums.length + 1)) / 2;
        for (int i = 0; i < nums.length; i++) {
            currentSum = currentSum + nums[i];
        }
        return actualSum - currentSum;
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

        int answer = missingNumber(arr);
        System.out.println("answer" + answer);

    }

}
