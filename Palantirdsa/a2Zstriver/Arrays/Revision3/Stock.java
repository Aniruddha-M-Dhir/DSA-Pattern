package Palantirdsa.a2Zstriver.Arrays.Revision3;

public class Stock {
    static int stock(int[] nums) {
        int bestBuy = nums[0];
        int maxProfit = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < bestBuy) {
                bestBuy = nums[i];
            }
            int profit = nums[i] - bestBuy;
            maxProfit = Math.max(maxProfit, profit);
        }
        return maxProfit;
    }

}
