class Solution {

    public int minimumDifference(int[] nums) {

        int n = nums.length;
        int half = n / 2;

        int total = 0;

        for (int num : nums) {
            total += num;
        }

        List<Integer>[] left = new ArrayList[half + 1];
        List<Integer>[] right = new ArrayList[half + 1];

        for (int i = 0; i <= half; i++) {
            left[i] = new ArrayList<>();
            right[i] = new ArrayList<>();
        }

        generate(nums, 0, half, 0, 0, left);
        generate(nums, half, n, 0, 0, right);

        int min = Integer.MAX_VALUE;

        for (int count = 0; count <= half; count++) {

            List<Integer> a = left[count];
            List<Integer> b = right[half - count];

            Collections.sort(b);

            for (int sum1 : a) {

                int target = total / 2 - sum1;

                int index = Collections.binarySearch(b, target);

                if (index < 0) {
                    index = -index - 1;
                }

                if (index < b.size()) {

                    int selectedSum = sum1 + b.get(index);

                    min = Math.min(
                        min,
                        Math.abs(total - 2 * selectedSum)
                    );
                }

                if (index > 0) {

                    int selectedSum = sum1 + b.get(index - 1);

                    min = Math.min(
                        min,
                        Math.abs(total - 2 * selectedSum)
                    );
                }
            }
        }

        return min;
    }


    void generate(
        int[] nums,
        int start,
        int end,
        int count,
        int sum,
        List<Integer>[] list
    ) {

        if (start == end) {
            list[count].add(sum);
            return;
        }
        generate(
            nums,
            start + 1,
            end,
            count + 1,
            sum + nums[start],
            list
        );
        generate(
            nums,
            start + 1,
            end,
            count,
            sum,
            list
        );
    }
}


