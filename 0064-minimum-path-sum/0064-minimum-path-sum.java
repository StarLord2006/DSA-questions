class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp=new int[grid.length][grid[0].length];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return rec(grid,grid.length,grid[0].length,0,0,dp);
    }
    int rec(int[][] grid,int m,int n,int r,int c,int[][] dp){
        if(r==m-1 && c==n-1){
            return grid[r][c];
        }
        if(r>=m || c>=n){
            return Integer.MAX_VALUE;
        }
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int right=rec(grid,m,n,r,c+1,dp);
        int down=rec(grid,m,n,r+1,c,dp);
        return dp[r][c]=grid[r][c]+Math.min(right,down);
        

    }
}