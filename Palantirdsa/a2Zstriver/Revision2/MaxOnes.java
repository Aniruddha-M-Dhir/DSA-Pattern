package Palantirdsa.a2Zstriver.Revision2;

public class MaxOnes {
    static int maxOnes(int[] arr) {
        int maxCount = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                count++;
                maxCount = Math.max(count, maxCount);

            } else if (arr[i] != 1) {
                count = 0;
            }
        }
        return maxCount;
    }

}
