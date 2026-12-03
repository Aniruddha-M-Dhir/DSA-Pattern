package Palantirdsa.arrays;

import java.util.*;

public class twoSumUnsorted {
    static String read(int n, int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int a = arr[i];
            int b = arr[i + 1];
            int more = target - a - b;
            if (map.containsKey(more)) {
                return "YES";
            }
            map.put(a, i);
        }
        return "no";

    }

}
