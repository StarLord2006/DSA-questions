class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp=new int[word1.length()][word2.length()];
        for(int[] arr:dp){
            Arrays.fill(arr,-1);
        }
        return rec(dp,word1,word2,word1.length()-1,word2.length()-1);
    }
    int rec(int[][] dp,String word1,String word2,int i,int j){
        if(i<0){
            return j+1;

        }
        if(j<0){
            return i+1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(word1.charAt(i)==word2.charAt(j)){
            return dp[i][j]=rec(dp,word1,word2,i-1,j-1);
        }
        return dp[i][j]=1+Math.min(rec(dp,word1,word2,i-1,j),rec(dp,word1,word2,i,j-1));
        
    }
    
}