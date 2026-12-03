package Palantirdsa.arrays;

import java.util.*;

public class containsDuplicate {
    static boolean containsDuplicate(int[] arr) {
        Arrays.sort(arr);
        int j = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[j]) {
                return true;
            } else {
                j++;
            }
        }
        return false;
    }

}
