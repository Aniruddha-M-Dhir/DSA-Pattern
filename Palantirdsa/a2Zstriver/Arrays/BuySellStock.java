package Palantirdsa.a2Zstriver.Arrays;

public class BuySellStock {
    static int buySell(int[] arr) {
        // int currentBuy = arr[0];
        // // int bestBuy = arr[0];
        // int maxProfit = 0;
        // for (int i = 1; i < arr.length; i++) {
        // if(arr[i]<currentBuy){
        // currentBuy = arr[i];

        // }
        // else{
        // int profit = arr[i] - currentBuy;
        // maxProfit = Math.max(profit, maxProfit);
        // }

        // }
        // return maxProfit;

        int currentPrice = arr[0];
        int maxProfit = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < currentPrice) {
                currentPrice = arr[i];
            } else {
                int price = arr[i] - currentPrice;
                maxProfit = Math.max(maxProfit, price);
            }

        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] arr = { 7, 1, 5, 3, 6, 4 };
        int answr = buySell(arr);
        System.out.println("answer" + answr);
        // for (int i = 0; i < arr.length; i++) {
        // System.out.println(arr[i] + " ");
        // }

    }

}
