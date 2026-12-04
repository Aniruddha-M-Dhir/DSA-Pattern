package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class MajorityElement {
    static int majorityElement(int[] nums) {
        int counter = 1;
        int maxCount = 1;
        int majority = nums[0];
        int j = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[j]) {
                counter++;

            } else {
                counter = 1;
                j = i;

            }
            if (counter > maxCount) {
                maxCount = counter;
                majority = nums[j];

            }
        }
        return majority;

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

        int answer = majorityElement(arr);
        System.out.println("answer" + answer);

    }

}
