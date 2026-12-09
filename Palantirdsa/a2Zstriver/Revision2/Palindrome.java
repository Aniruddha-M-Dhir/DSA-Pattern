package Palantirdsa.a2Zstriver.Revision2;

import java.util.*;

public class Palindrome {
    static boolean palidrome(String str) {
        int start = 0;
        int end = str.length() - 1;
        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;

            }
            start++;
            end--;
        }
        return true;

    }

}
