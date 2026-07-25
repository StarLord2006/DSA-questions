class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int[] dp1=new int[nums.length];
        int[] dp2=new int[nums.length];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        return Math.max(rec(1,nums.length-1,nums,dp1),rec(0,nums.length-2,nums,dp2));
    }
    int rec(int i,int n,int[] nums,int[] dp){
        if(n<i) return 0;
        if(n==i) return nums[i];
        if(dp[n]!=-1) return dp[n];
        int take=rec(i,n-2,nums,dp)+nums[n];
        int nt=rec(i,n-1,nums,dp);
        return dp[n]=Math.max(take,nt);
    }
}