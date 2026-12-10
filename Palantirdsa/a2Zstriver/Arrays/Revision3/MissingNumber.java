package Palantirdsa.a2Zstriver.Arrays.Revision3;

public class MissingNumber {
    static int missing(int[] arr) {
        // int len = arr.length;
        // int actualSum = (len*(len+1))/2;
        // int sum = 0;
        // for(int i = 0;i<arr.length;i++){
        // sum = sum+arr[i];

        // }
        // return actualSum-sum;
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ i ^ arr[i];
        }
        return xor;
    }

}
