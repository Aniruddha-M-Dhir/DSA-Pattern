package Palantirdsa.a2Zstriver.Revision2;

import java.util.*;

public class RemoveDuplicates {
    static int removeDuplicates(int[] arr) {
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for(int i = 0;i<arr.length;i++){
        // int number = arr[i];
        // if(map.containsKey(number)){
        // int count = map.get(number);
        // map.put(number,count+1 );
        // }
        // else{
        // map.put( number, 1);
        // }
        // }
        // return map.size();

        // }

        int i = 0;
        for (int j = i; j < arr.length; j++) {
            if (arr[j] != arr[i]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }
        return i + 1;

    }
}
