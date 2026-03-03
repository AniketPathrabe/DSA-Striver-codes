package Arrays;

public class BestTimeToBuyandSellStock {
    //    You are given an array prices[] where prices[i] is the price of a stock on day i.
//    You can buy once and sell once
//    You must buy before you sell
//    Find the maximum profit
//    If no profit is possible, return 0
    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        System.out.println(maxProfitOptimal(prices));
    }

    public static int maxProfitBrute(int[] prices) {
//🔹 Idea
//        Try all possible buy–sell pairs and track the maximum profit.
//    Complexity
//        Time: O(N²)
//        Space: O(1)
        int maxprofit = 0;

        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {

                maxprofit = Math.max(maxprofit, prices[j] - prices[i]);
            }
        }
        return maxprofit;

    }

    public static int maxProfitBetter(int[] prices) {
//        🔹 Idea
//        Track the minimum price so far
//        At each step, compute profit if sold today
//        Complexity
//        Time: O(N)
//        Space: O(1)
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
        }
        return maxProfit;
    }

    public static int maxProfitOptimal(int[] prices) {
       // To maximize profit, you should always buy at the lowest price before today and sell today.
//        Complexity
//        Time: O(N)
//        Space: O(1)
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            if (price < minPrice) {
                minPrice = price;   // best day to buy so far
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }
        return maxProfit;
    }

}
