package Palantirdsa.a2Zstriver.Revision;

public class Stock {
    static int stock(int[] arr) {
        int maxProfit = 0;
        int bestBuy = arr[0];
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
