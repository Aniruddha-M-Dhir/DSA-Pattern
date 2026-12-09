package Palantirdsa.a2Zstriver.Revision2;

public class SingleNum {
    static int missing(int[] nums) {
        int xor = 0;
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }
        return xor;

    }

}
