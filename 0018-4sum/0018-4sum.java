class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int n1 = nums[i];
                int n2 = nums[j];
                int left = j + 1;
                int right = nums.length - 1;
                if (i > 0 && nums[i] == nums[i - 1])
                    continue;

                if (j > i + 1 && nums[j] == nums[j - 1])
                    continue;
                while (left < right) {
                    long sum = (long)n1 + n2 + nums[left] + nums[right];
                    if (sum == target) {
                        ans.add(Arrays.asList(n1, n2, nums[left], nums[right]));
                        left++;
                        right--;
                        while (left < right && nums[left] == nums[left - 1])
                            left++;
                        while (left < right && nums[right] == nums[right + 1])
                            right--;
                    }

                    else if (sum < target)
                        left++;
                    else
                        right--;
                }
            }
        }
        return ans;
    }
}