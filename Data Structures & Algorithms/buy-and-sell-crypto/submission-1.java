class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length == 1)
            return 0;

        int lowest = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            maxProfit = Math.max(maxProfit, prices[i] - lowest);
            lowest = Math.min(lowest, prices[i]);
        }

        return maxProfit;
    }
}
