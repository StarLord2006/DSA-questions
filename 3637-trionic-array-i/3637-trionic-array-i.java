class Solution {
    public boolean isTrionic(int[] nums) {
        int n = nums.length;
        int i = 0;

        // Phase 1: Increasing
        while (i < n - 1 && nums[i] < nums[i + 1]) {
            i++;
        }

        // Must have at least one increasing step
        if (i == 0) return false;

        int peak = i;

        // Phase 2: Decreasing
        while (i < n - 1 && nums[i] > nums[i + 1]) {
            i++;
        }

        // Must have at least one decreasing step
        if (i == peak) return false;

        int valley = i;

        // Phase 3: Increasing
        while (i < n - 1 && nums[i] < nums[i + 1]) {
            i++;
        }

        // Must have at least one increasing step
        if (i == valley) return false;

        // Must consume the entire array
        return i == n - 1;
    }
}