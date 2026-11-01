class Solution {
    public int hammingWeight(int n) {
        int ans=0;
        // int len=n.length-1;
        while(n!=0){
            if((n&1)!=0){
                ans+=1;
            }
            n=n>>>1;
        }
        return ans;
    }
}