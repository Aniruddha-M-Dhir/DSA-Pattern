package Palantirdsa.a2Zstriver.Arrays;

import java.util.Scanner;

public class RemoveDuplicate {
    static int removeDuplicates(int[] nums) {
        int counter = 1;
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != nums[j]) {
                counter++;
                j++;
            }
        }
        return counter;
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

        int answer = removeDuplicates(arr);
        System.out.println("answer" + answer);

    }
}
