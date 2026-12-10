package Palantirdsa.a2Zstriver.Arrays.Revision3;

/**
 * IsSorted
 */
public class IsSorted {
    static boolean sorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

}