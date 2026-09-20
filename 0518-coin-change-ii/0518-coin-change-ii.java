class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp=new int[coins.length][amount+1];
        for (int i = 0; i < coins.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return rec(dp,amount,coins,0,0);
    }
    
    int rec(int[][] dp,int amount,int[] coins,int idx,int sum){
       
        if(sum==amount){
            return 1;
        }
            
        if(sum>amount){
            return 0;
        }
        if(idx>=coins.length){
            return 0;
        }
        if(dp[idx][sum]!=-1){
            return dp[idx][sum];
        }
        int take=rec(dp,amount,coins,idx+1,sum);
        int not=rec(dp,amount,coins,idx,sum+coins[idx]);
        return dp[idx][sum]=take+not;
    }
    
}