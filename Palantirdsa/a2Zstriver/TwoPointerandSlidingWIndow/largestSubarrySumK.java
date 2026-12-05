package Palantirdsa.a2Zstriver.TwoPointerandSlidingWIndow;
// find largest subarray with sum <=k

public class largestSubarrySumK {
    static int longestSubArray(int[] arr, int target) {
        int left = 0;
        // int right = 0;
        int sum = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {
            sum = sum + arr[right];

            while (sum > target) {
                sum = sum - arr[left];
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);

        }
        return maxLength;
    }

}
