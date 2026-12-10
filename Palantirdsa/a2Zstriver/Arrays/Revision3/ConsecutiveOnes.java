package Palantirdsa.a2Zstriver.Arrays.Revision3;

public class ConsecutiveOnes {
    static int ones(int[] arr) {
        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                count++;
                maxCount = Math.max(maxCount, count);

            } else if (arr[i] != 0) {
                count = 0;
            }
        }
        return maxCount;
    }

}
