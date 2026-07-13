class Solution {
    public int maxProduct(int[] nums) {
        int left=0;
        int right=0;
        int prod=1;
        
        int max=Integer.MIN_VALUE;
        while(right<nums.length){
            if(prod==0){
                prod=1;
                
            } 
            
                
            prod*=nums[right];
            max=Math.max(prod,max);
                
            
            right++;
            
        }
        prod=1;
        left=nums.length-1;
        right=nums.length-1;
        while(right>=0){
            prod*=nums[right];
            max=Math.max(prod,max);
            if(prod==0) prod=1;
            right--;
        }

        
        return max;
    }
}