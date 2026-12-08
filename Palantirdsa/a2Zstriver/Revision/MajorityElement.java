package Palantirdsa.a2Zstriver.Revision;

import java.util.*;

public class MajorityElement {
    // appears more than n/2 times
    static int majority(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int target = arr.length / 2;
        for (int i = 0; i < arr.length; i++) {
            int number = arr[i];
            if (map.containsKey(number)) {
                int count = map.get(number);
                map.put(number, count + 1);
            } else {
                map.put(number, 1);
            }
            if (map.get(number) > target) {
                return number;
            }
        }
        return -1;

    }

}
