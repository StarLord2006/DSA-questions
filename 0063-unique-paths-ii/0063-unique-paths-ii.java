class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        int[][] dp=new int[o.length][o[0].length];
        for(int[] row:dp){

        Arrays.fill(row,-1);
        }
        return rec(o.length,o[0].length,0,0,dp,o);
    }
    int rec(int m,int n,int r,int c,int[][] dp,int[][] o){
     
        if (r >= m || c >= n) {
            return 0;
        }
        if(o[r][c]==1) return 0;
        if (r == m - 1 && c == n - 1) {
            return 1;
        }
        
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int down=rec(m,n,r+1,c,dp,o);
        int right=rec(m,n,r,c+1,dp,o);
        return dp[r][c]=down+right;
        

    }
}