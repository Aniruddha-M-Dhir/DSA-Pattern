package Palantirdsa.a2Zstriver.Revision;

import java.util.*;

public class FindOneInPair {
    // all numbers appear in pairs except one. find it
    static int findOne(int[] arr) {
        int xor = 0;
        for (int i = 0; i < arr.length; i++) {
            xor = xor ^ arr[i];
        }
        return xor;
    }

}
