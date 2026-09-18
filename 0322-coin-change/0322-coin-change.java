class Solution {

    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length][amount + 1];

        for(int i = 0; i < coins.length; i++){
            Arrays.fill(dp[i], -1);
        }

        int answer = rec(coins, amount, 0, 0, dp);

        if(answer == Integer.MAX_VALUE){
            return -1;
        }

        return answer;
    }

    int rec(int[] coins, int amount, int idx, int sum, int[][] dp){
        if(sum == amount){
            return 0;
        }
        if(idx == coins.length){
            return Integer.MAX_VALUE;
        }
        if(dp[idx][sum] != -1){
            return dp[idx][sum];
        }
        int notTake = rec(coins, amount, idx + 1, sum, dp);

        int take = Integer.MAX_VALUE;
        if(coins[idx] <= amount - sum){

            int result = rec(
                coins,
                amount,
                idx,
                sum + coins[idx],
                dp
            );
            if(result != Integer.MAX_VALUE){
                take = 1 + result;
            }
        }

        dp[idx][sum] = Math.min(take, notTake);

        return dp[idx][sum];
    }
}