package Palantirdsa.a2Zstriver.BinarySearch;

public class searchX {
    static int search(int[] nums, int target) {
        /*
         * int low = 0;
         * int high = nums.length - 1;
         * while (low <= high) {
         * int mid = low + ((low + high) / 2);
         * if (nums[mid] == target) {
         * return mid;
         * } else if (target > nums[mid]) {
         * low = mid + 1;
         * 
         * } else {
         * high = mid - 1;
         * }
         * }
         * return -1;
         */

        /*
         * int low = 0;
         * int high = nums.length - 1;
         * while (low <= high) {
         * int mid = (low + high) / 2;
         * if (nums[mid] == target) {
         * return mid;
         * } else if (nums[mid] < target) {
         * low = mid + 1;
         * } else {
         * high = mid - 1;
         * }
         * }
         * return -1;
         */

        // int low = 0;
        // int high = nums.length - 1;
        // while (low <= high) {
        // int mid = low + ((high - low) / 2);
        // if (nums[mid] == target) {
        // return mid;
        // } else if (nums[mid] > target) {
        // low = mid + 1;
        // } else if (nums[mid] < target) {
        // high = mid - 1;
        // }
        // }
        // return -1;

        int low = 0;
        int high = nums.length - 1;
        for (int i = 0; i < nums.length; i++) {
            int mid = (low + (high - low)) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;

            }
        }
        return -1;

    }
}