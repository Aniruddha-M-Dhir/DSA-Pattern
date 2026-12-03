package Palantirdsa.arrays;

import java.util.Scanner;

//given array of size N and 1 to N numbers. one will be missing.
//appraoach = actual sum - current sum = missing number
public class missingNumber {
    static int missingNum(int[] arr, int n) {
        int sum = 0;
        int actualSum = (n * (n + 1)) / 2;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }
        return actualSum - sum;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();
        // System.out.println("enter d rotation");
        // int d = sc.nextInt();
        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        int answer = missingNum(arr, n);

        System.out.println("answer" + answer);
        System.out.println();

    }

}
