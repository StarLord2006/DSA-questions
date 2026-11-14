class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] pre=new int[nums.length];
        int[] suff=new int[nums.length];
        int[] ans=new int[nums.length];
       
        suff[n-1]=nums[n-1];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=pre[i-1]*nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            suff[i]=suff[i+1]*nums[i];
        }
        ans[nums.length-1]=pre[nums.length-2];
        ans[0]=suff[1];
        for(int i=1;i<nums.length-1;i++){
            ans[i]=pre[i-1]*suff[i+1];
        }
        return ans;
    }
}