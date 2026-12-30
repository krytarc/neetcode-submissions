class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0, buy = 0;

        for (int i = 0; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - prices[buy]);
            if (prices[buy] > prices[i]) {
                buy = i;
            }
        }

        return maxProfit;
    }
}
