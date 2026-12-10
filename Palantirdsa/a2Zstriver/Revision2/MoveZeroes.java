package Palantirdsa.a2Zstriver.Revision2;

public class MoveZeroes {
    static void move(int[] nums) {
        int i = 0;
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != 0) {
                nums[i] = nums[j];
                i++;

            }

        }
        while (i < nums.length) {
            nums[i] = 0;
            i++;

        }

    }

}
