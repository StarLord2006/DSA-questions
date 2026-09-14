class Solution {

   
    public boolean canPartition(int[] nums) {

        int total = 0;

        
        for (int num : nums) {
            total += num;
        }

        if (total % 2 != 0) {
            return false;
        }

      
        int target = total / 2;

        Boolean[][] dp =
            new Boolean[nums.length][target + 1];

        return rec(nums, 0, target, dp);
    }
    boolean rec(int[] nums, int idx, int target,
                Boolean[][] dp) {
        if (target == 0) {
            return true;
        }
        if (idx == nums.length) {
            return false;
        }
        if (dp[idx][target] != null) {
            return dp[idx][target];
        }
        boolean notTake =
            rec(nums, idx + 1, target, dp);


        boolean take = false;

        if (nums[idx] <= target) {

            take = rec(
                nums,
                idx + 1,
                target - nums[idx],
                dp
            );
        }

        dp[idx][target] = take || notTake;

        return dp[idx][target];
    }
}