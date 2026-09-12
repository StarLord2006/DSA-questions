class Solution {

    public int findTargetSumWays(int[] nums, int target) {

        int totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        if (target > totalSum || target < -totalSum) {
            return 0;
        }

        int offset = totalSum;

        int[][] dp = new int[nums.length][2 * totalSum + 1];

        for (int i = 0; i < nums.length; i++) {
            java.util.Arrays.fill(dp[i], -1);
        }

        return rec(nums, target, dp, 0, 0, offset);
    }

    int rec(int[] nums, int target, int[][] dp,
            int idx, int sum, int offset) {

        if (idx == nums.length) {

            if (sum == target) {
                return 1;
            }

            return 0;
        }

        if (dp[idx][sum + offset] != -1) {
            return dp[idx][sum + offset];
        }

        int plus = rec(
            nums,
            target,
            dp,
            idx + 1,
            sum + nums[idx],
            offset
        );

      
        int minus = rec(
            nums,
            target,
            dp,
            idx + 1,
            sum - nums[idx],
            offset
        );

        dp[idx][sum + offset] = plus + minus;

        return dp[idx][sum + offset];
    }
}