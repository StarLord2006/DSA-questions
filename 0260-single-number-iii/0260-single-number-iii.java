class Solution {
    public int[] singleNumber(int[] nums) {
        int[] ans=new int[2];
        int ind=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length && ind<2;){
            if(i+1<nums.length && nums[i]==nums[i+1]){
                
                    i+=2;
            }    
            else{
                    ans[ind]=nums[i];
                    ind++;
                    i++;
                
            }
            
            
            
        }
        return ans;
    
    }
}