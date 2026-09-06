class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;

        int[] suff = new int[n];
        int[] pref = new int[n];

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // Prefix Maximum
        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);
            pref[i] = max;
        }

        // Suffix Minimum
        for (int i = n - 1; i >= 0; i--) {
            min = Math.min(min, nums[i]);
            suff[i] = min;
        }

        // Find first stable index
        for (int i = 0; i < n; i++) {
            if ((long) pref[i] - suff[i] <= k) {
                return i;
            }
        }

        return -1;
    }
}