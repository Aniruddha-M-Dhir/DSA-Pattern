package Palantirdsa.a2Zstriver.Revision;

public class findMissingNumber {
    static int missing(int[] arr) {
        // int xor = 0;
        int actualSum = (arr.length * (arr.length + 1)) / 2;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];
            // xor = arr[i]^arr[i];

        }
        return actualSum - sum;
    }

}
