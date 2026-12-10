package Palantirdsa.a2Zstriver.Arrays.Revision3;

import java.util.*;

public class RemoveDuplicates {
    static int countDuplicates(int[] arr) {
        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i = 0;i<arr.length;i++){
        // int number = arr[i];
        // if(map.containsKey(number)){
        // int count = map.get(number);
        // map.put(number, count+1);
        // }
        // else{
        // map.put(number, 1);
        // }
        // }
        // return map.size();

        int j = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                arr[j + 1] = arr[i];
                j++;
            }

        }
        return j + 1;

    }

}
