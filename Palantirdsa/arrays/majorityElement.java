package Palantirdsa.arrays;

import java.util.*;

import java.util.HashMap;
import java.util.Map;

public class majorityElement {

    static int majorityElement(int[] arr, int n) {
        Map<Integer, Integer> map = new HashMap<>();

        // Count each number
        for (int i = 0; i < n; i++) {
            int number = arr[i];

            if (map.containsKey(number)) {
                int count = map.get(number);
                map.put(number, count + 1);
            } else {
                map.put(number, 1);
            }
        }

        // Find the majority element
        for (int i = 0; i < n; i++) {
            int number = arr[i];
            int count = map.get(number);

            if (count > n / 2) {
                return number;
            }
        }

        return -1;
    }
}