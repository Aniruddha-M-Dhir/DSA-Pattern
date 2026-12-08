package Palantirdsa.a2Zstriver.Revision;

import java.util.Scanner;

/**
 * MaxOnes
 */
public class MaxOnes {
    static int findMaxConsecutiveOnes(int[] arr) {
        // int j = -1;
        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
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
