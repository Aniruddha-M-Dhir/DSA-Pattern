package Palantirdsa.a2Zstriver.Arrays.Revision3;

/**
 * SingleNum
 */
public class SingleNum {
    static int num(int[] arr) {
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ arr[i];
        }
        return xor;
    }

}