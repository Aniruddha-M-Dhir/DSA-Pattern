package Palantirdsa.a2Zstriver.Revision;

import java.util.*;

public class TwoSumUnsorted {

    static int[] two(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int number = arr[i];
            int needed = target - number;
            if (map.containsKey(needed)) {
                return new int[] { map.get(number), i };
            } else {
                map.put(number, i);
            }

        }
        return new int[] { -1, -1 };

    }
}
