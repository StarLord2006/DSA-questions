
class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int c = 1;
        int cd = 1;
        int maxi = 1;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] > nums[i - 1]) {
                c++;
                cd = 1;
            }

            else if (nums[i] < nums[i - 1]) {
                cd++;
                c = 1;
            }

            else {
                c = 1;
                cd = 1;
            }

            maxi = Math.max(maxi, Math.max(c, cd));
        }

        return maxi;
    }
}
