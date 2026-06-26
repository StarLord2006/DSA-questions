class Solution {
    public int countValidSubarrays(int[] nums, int x) {
        int count=0;
        
        for(int i=0;i<nums.length;i++){
            long sum=0;
            for(int j=i;j<nums.length;j++){
                

                
                sum+=nums[j];
                String sum2 = String.valueOf(sum);
                if(sum2.charAt(0)-'0'==x && sum2.charAt(sum2.length()-1)-'0'==x){
                    count+=1;
                }
            }
        }
        return count;
    }
}