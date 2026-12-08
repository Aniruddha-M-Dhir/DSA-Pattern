package Palantirdsa.a2Zstriver.Revision;

import java.util.Scanner;

public class RemoveDuplicates {
    static int removeDuplicates(int[] arr) {
        int count = 1;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                count++;

            }

        }
        return count;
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
