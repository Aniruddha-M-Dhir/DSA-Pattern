package Palantirdsa.a2Zstriver.Revision2;

import java.util.*;

public class MissingNum {
    static int missing(int[] nums) {
        int n = nums.length;
        int actualSum = (n * (n + 1)) / 2;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        return actualSum - sum;

    }

}
