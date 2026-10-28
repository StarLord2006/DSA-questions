import java.util.Arrays;

class Solution {
    int[][][] dp;

    public int maxProfit(int[] prices) {
        int n = prices.length;
        dp = new int[n][2][2];

        for (int i = 0; i < n; i++) {
            for (int buy = 0; buy < 2; buy++) {
                Arrays.fill(dp[i][buy], -1);
            }
        }

        return rec(prices, 0, 0, 0);
    }

    int rec(int[] prices, int i, int buy, int transac) {
        if (i == prices.length || transac == 2) {
            return 0;
        }

        if (dp[i][buy][transac] != -1) {
            return dp[i][buy][transac];
        }

        int take;
        int notTake;

        if (buy == 0) {
            // Buy the stock or skip
            take = -prices[i] + rec(prices, i + 1, 1, transac);
            notTake = rec(prices, i + 1, 0, transac);
        } else {
            // Sell the stock or hold
            take = prices[i] + rec(prices, i + 1, 0, transac + 1);
            notTake = rec(prices, i + 1, 1, transac);
        }

        return dp[i][buy][transac] = Math.max(take, notTake);
    }
}