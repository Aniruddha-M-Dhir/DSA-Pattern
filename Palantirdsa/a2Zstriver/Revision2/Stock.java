package Palantirdsa.a2Zstriver.Revision2;

public class Stock {
    static int buySell(int[] arr) {
        int bestBuy = arr[0];
        int maxProfit = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < bestBuy) {
                bestBuy = arr[i];

            }
            int profit = arr[i] - bestBuy;
            maxProfit = Math.max(profit, maxProfit);
        }
        return maxProfit;
    }

}
