package Palantirdsa.a2Zstriver.Arrays;

import java.util.*;

import java.util.Scanner;

public class MajorityElement {
    static int majorityElement(int[] nums) {
        /*
         * int counter = 1;
         * int maxCount = 1;
         * int majority = nums[0];
         * int j = 0;
         * for (int i = 1; i < nums.length; i++) {
         * if (nums[i] == nums[j]) {
         * counter++;
         * 
         * } else {
         * counter = 1;
         * j = i;
         * 
         * }
         * if (counter > maxCount) {
         * maxCount = counter;
         * majority = nums[j];
         * 
         * }
         * }
         * return majority;
         */

        // HashMap<Integer, Integer> map = new HashMap<>();
        // //int counter = 1;
        // //int maxCounter = 1;
        // int target = nums.length/2;
        // for(int i = 0;i<nums.length;i++){
        // int number = nums[i];
        // if (map.containsKey(number) ){
        // int counter = map.get(number);
        // map.put(number, counter+1);

        // }
        // else {
        // map.put(number, 1);
        // }
        // if(map.get(number)>target){
        // return number;
        // }

        HashMap<Integer, Integer> map = new HashMap<>();
        int target = nums.length / 2;
        for (int i = 0; i < nums.length; i++) {
            int number = nums[i];
            if (map.containsKey(number)) {
                int counter = map.get(number);
                map.put(number, counter + 1);
            } else {
                map.put(number, 1);
            }
            if (map.get(number) > target) {
                return number;
            }
        }

    }

    /*
     * int count = 0;
     * int target = (nums.length) / 2;
     * int j = 0;
     * for (int i = j + 1; i < nums.length; i++) {
     * if (nums[i] == nums[j]) {
     * count++;
     * if (count > target) {
     * return nums[j];
     * }
     * } else {
     * count = 0;
     * j++;
     * }
     * }
     * return -1;
     */

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num elements");
        int n = sc.nextInt();

        System.out.println("enter array");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int answer = majorityElement(arr);
        System.out.println("answer" + answer);

    }

}
