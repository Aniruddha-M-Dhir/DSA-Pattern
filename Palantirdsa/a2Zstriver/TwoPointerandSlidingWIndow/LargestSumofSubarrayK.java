package Palantirdsa.a2Zstriver.TwoPointerandSlidingWIndow;

public class LargestSumofSubarrayK {
    // find the subarray of size k with the largest sum.

    static int largestSum(int[] arr, int k) {
        int left = 0;
        int right = k - 1;
        int sum = 0;

        for (int i = 0; i <= right; i++) {
            sum = sum + arr[i];
        }
        int maxSum = sum;

        while (right + 1 < arr.length) {
            sum = sum - arr[left - 1];
            left++;
            right++;
            sum = sum + arr[right];
            maxSum = Math.max(maxSum, sum);

        }
        return maxSum;

    }

}
