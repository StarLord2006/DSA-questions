
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int m = n - 1;

        int[] leftRun = new int[m];
        int[] rightRun = new int[m];

        // Consecutive equal differences from left
        leftRun[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                leftRun[i] = leftRun[i - 1] + 1;
            } else {
                leftRun[i] = 1;
            }
        }

        // Consecutive equal differences from right
        rightRun[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                rightRun[i] = rightRun[i + 1] + 1;
            } else {
                rightRun[i] = 1;
            }
        }

        // Case 1: Change an endpoint
        int maxRun = 1;

        for (int i = 0; i < m; i++) {
            maxRun = Math.max(maxRun, leftRun[i]);
        }

        int ans = Math.min(n, maxRun + 2);

        // Case 2: Change a middle element
        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            // Replacement must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            int d = (nums[i + 1] - nums[i - 1]) / 2;

            int left = 0;
            int right = 0;

            // Extend towards left
            if (i >= 2 && diff[i - 2] == d) {
                left = leftRun[i - 2];
            }

            // Extend towards right
            if (i + 1 < m && diff[i + 1] == d) {
                right = rightRun[i + 1];
            }

            int length = left + right + 3;

            ans = Math.max(ans, length);
        }

        return Math.min(n, ans);
    }
}
