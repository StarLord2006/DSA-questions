
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        long templ = 0;

        for (int a : nums) {
            total += a;
        }

        int[] difference = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            templ += nums[i];

            long tempr = total - templ;

            long leftAvg = templ / (i + 1);

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = tempr / (nums.length - i - 1);
            }

            difference[i] = (int)Math.abs(leftAvg - rightAvg);
        }

        int min = Integer.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < nums.length; i++) {
            if (difference[i] < min) {
                min = difference[i];
                idx = i;
            }
        }

        return idx;
    }
}
