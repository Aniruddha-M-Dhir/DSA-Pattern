package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

public class TwoSumSorted {
    static int[] twoSum(int[] arr, int target) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            if (arr[i] + arr[j] == target) {
                return new int[] { i, j };
            } else if (arr[i] + arr[j] > target) {
                j--;
            } else {
                i++;
            }
        }
        return new int[] { -1, -1 };
    }

   h

}
