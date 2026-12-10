package Palantirdsa.a2Zstriver.Arrays.Revision3;

import java.util.*;

public class TwoSum {
    static int[] unsortedSum(int[] nums, int target) {
        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i = 0;i<nums.length;i++){
        // int number = nums[i];
        // int needed = target-number;
        // if(map.containsKey(needed)){
        // return new int [] {map.get(needed), i};
        // }
        // else{
        // map.put(number, i);
        // }

        // }
        // return new int [] {-1,-1};

        Arrays.sort(nums);
        int start = 0;
        int end = nums.length - 1;
        while (start < end) {
            int sum = nums[start] + nums[end];
            if (sum == target) {
                return new int[] { start, end };
            } else if (sum > target) {
                end--;
            } else {
                start++;
            }

        }
        return new int[] { -1, -1 };

    }

}
