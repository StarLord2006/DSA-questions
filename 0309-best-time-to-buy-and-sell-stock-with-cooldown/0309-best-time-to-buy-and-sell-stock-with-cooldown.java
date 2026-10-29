class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];

        for (int i = 0; i < prices.length; i++) {
            for (int j = 0; j < 2; j++) {
                dp[i][j] = -1;
            }
        }

        return rec(dp, prices, 0, 0);
    }

    int rec(int[][] dp, int[] prices, int buy, int i) {
        if (i >= prices.length) {
            return 0;
        }

        if (dp[i][buy] != -1) {
            return dp[i][buy];
        }

        int take;
        int not;

        if (buy == 0) {
            // Buy today
            take = -prices[i] + rec(dp, prices, 1, i + 1);

            // Skip today
            not = rec(dp, prices, 0, i + 1);
        } else {
            // Sell today; skip the next day due to cooldown
            take = prices[i] + rec(dp, prices, 0, i + 2);

            // Hold the stock
            not = rec(dp, prices, 1, i + 1);
        }

        return dp[i][buy] = Math.max(take, not);
    }
}