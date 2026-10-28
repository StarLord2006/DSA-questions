class Solution {
    public int maxProfit(int k, int[] prices) {
        int[][][] dp=new int[prices.length][2][k];
        for (int i = 0; i < prices.length; i++) {
            for (int buy = 0; buy < 2; buy++) {
                Arrays.fill(dp[i][buy], -1);
            }
        }
        return rec(dp,prices,k,0,0,0);
    }
    int rec(int[][][] dp, int[] prices,int k,int i,int buy,int transac){
        if(transac==k || i==prices.length) return 0;
        int take;
        int not;
        if(dp[i][buy][transac]!=-1){
            return dp[i][buy][transac];
        }
        if(buy==0){
            take=-prices[i]+rec(dp,prices,k,i+1,buy+1,transac);
            not=rec(dp,prices,k,i+1,buy,transac);
        }
        else{
            take=prices[i]+rec(dp,prices,k,i+1,buy-1,transac+1);
            not=rec(dp,prices,k,i+1,buy,transac);
        }
        return dp[i][buy][transac]=Math.max(take,not);

    }
}