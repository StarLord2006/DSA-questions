class Solution {
    public int trap(int[] h) {
        int lmax=0;
        int rmax=0,l=0,r=h.length-1,ans=0;
        while(l<r){
            if(h[l]<=h[r]){
                if(h[l]<=lmax){
                    ans+=lmax-h[l];
                }
                else{
                    lmax=h[l];

                }
                l++;
            
            }
            else{
                if(h[r]<=rmax){
                    ans+=rmax-h[r];
                }
                else{
                    rmax=h[r];
                }
                r--;
            }

        }
        return ans;
    }
}