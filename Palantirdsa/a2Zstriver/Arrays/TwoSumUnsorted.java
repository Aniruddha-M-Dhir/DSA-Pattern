package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

public class TwoSumUnsorted {
    static int[] twoSum(int[] nums, int target) {
        /*
         * HashMap<Integer, Integer> map = new HashMap<>();
         * 
         * for(int i = 0; i<nums.length; i++){
         * int number = nums[i];
         * int needed = target-number;
         * if(map.containsKey(needed)){
         * return new int[] {map.get(needed),i};
         * 
         * }
         * map.put (number,i);
         * }
         * return new int [] {-1,-1};
         */

        /*
         * HashMap<Integer, Integer> map = new HashMap<>();
         * for (int i = 0; i < nums.length; i++) {
         * int number = nums[i];
         * int needed = target - number; // target =number + x(in map)
         * if (map.containsKey(needed)) {
         * return new int[] { map.get(needed), i };
         * }
         * map.put(number, i);
         * 
         * }
         * return new int[] { -1, -1 };
         */

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int number = nums[i];
            int needed = target - number;
            if (map.containsKey(needed)) {
                return new int[] { (map.get(number)), i };
            }
            map.put(number, i);
        }
        return new int[] { -1, -1 };

    }
}
