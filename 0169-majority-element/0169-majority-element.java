class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int c=1;
        int n=0;
        while(n<nums.length){
            if(n+1<nums.length && nums[n]!=nums[n+1]){
                c=1;
                n++;
            }
            else{
                c++;
                if(c>nums.length/2){
                    return nums[n];
                }
                n++;
            }
        }
        return -1;
    }
}