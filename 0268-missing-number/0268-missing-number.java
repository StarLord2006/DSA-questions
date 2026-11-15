class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum=0;
        int actu=0;
        for(int i=0;i<nums.length;i++){
            sum+=i;
            actu+=nums[i];
        }
        sum+=nums.length;
        return sum-actu;

    }
}