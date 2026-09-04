import java.util.*;

class Solution {

    public int[] maxSlidingWindow(int[] nums, int k) {

        // Stores indices of useful elements
        Deque<Integer> dq = new ArrayDeque<>();

        // Result array
        int[] result = new int[nums.length - k + 1];

        // Index for result array
        int resultIndex = 0;

        // Go through every element
        for (int i = 0; i < nums.length; i++) {

            // STEP 1:
            // Remove indices that are outside the current window
            //
            // Current window starts at i - k + 1
            //
            // So any index <= i - k is outside
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }


            // STEP 2:
            // Remove smaller elements from the back
            //
            // They can never become maximum because nums[i]
            // is bigger and will remain in future windows longer
            while (!dq.isEmpty()
                    && nums[dq.peekLast()] < nums[i]) {

                dq.pollLast();
            }


            // STEP 3:
            // Add current index
            dq.offerLast(i);


            // STEP 4:
            // Once we have a complete window of size k,
            // the front of deque contains the maximum
            if (i >= k - 1) {
                result[resultIndex] = nums[dq.peekFirst()];
                resultIndex++;
            }
        }

        return result;
    }
}