import java.util.Arrays;

class Solution {
    int[][] dp;

    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        dp = new int[n][2];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return rec(prices, fee, 0, 0);
    }

    int rec(int[] prices, int fee, int i, int buy) {
        if (i == prices.length) {
            return 0;
        }

        if (dp[i][buy] != -1) {
            return dp[i][buy];
        }

        int take;
        int notTake;

        if (buy == 0) {
            // Buy or skip
            take = -prices[i] + rec(prices, fee, i + 1, 1);
            notTake = rec(prices, fee, i + 1, 0);
        } else {
            // Sell or hold
            take = prices[i] - fee + rec(prices, fee, i + 1, 0);
            notTake = rec(prices, fee, i + 1, 1);
        }

        return dp[i][buy] = Math.max(take, notTake);
    }
}