package Palantirdsa.arrays;

public class moveZeroesToEnd {
    static void zeroesToEnd(int[] arr, int n) {
        int j = -1;
        // this loop ensures j is at the first zero in array
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                j = i;
                break;

            }
        }
        for (int i = j + 1; i < n; i++) {
            if (arr[0] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

    }

}
