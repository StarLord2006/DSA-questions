class Solution {
    Boolean[] dp;

    public boolean wordBreak(String s, List<String> wordDict) {
        dp=new Boolean[s.length()];
        return rec(s,0,wordDict);

    }
    boolean rec(String s,int idx,List<String> dict){
        if(s.length()==idx){
            return true;
        }
        if(dp[idx]!=null){
            return dp[idx];
        }
        for(int i=idx;i<s.length();i++){
            String sub=s.substring(idx,i+1);
            if(dict.contains(sub)){
                if(rec(s,i+1,dict)){

                    return dp[idx]=true;
                }
                
            }
        }
        return dp[idx]=false;
    }
}