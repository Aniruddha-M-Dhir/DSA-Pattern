package Palantirdsa.a2Zstriver.Revision;

import java.util.Scanner;

public class MoveZeroes {
    static void moveZeroesToEnd(int[] arr) {
        int i = Integer.MIN_VALUE;
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] == 0) {
                i = j;
                break;
            }
        }
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;

            }

        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int in = sc.nextInt();
        int[] arr = new int[in];
        System.out.println("enter elements of array");
        for (int i = 0; i < in; i++) {
            arr[i] = sc.nextInt();

        }
        moveZeroesToEnd(arr);
        System.out.println("answer");
        for (int i = 0; i < in; i++) {
            System.out.println(arr[i] + " ");

        }

    }

}
