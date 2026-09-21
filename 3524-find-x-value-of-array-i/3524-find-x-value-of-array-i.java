
class Solution {

    public long[] resultArray(int[] nums, int k) {

        long[] answer = new long[k];

        // dp[r] = previous index par end hone wale
        // subarrays jinka product % k = r hai
        long[] dp = new long[k];

        for (int num : nums) {

            long[] newDp = new long[k];

            // 1. Sirf current number se naya subarray start karo
            int remainder = num % k;

            newDp[remainder]++;

            // 2. Previous subarrays ko current number se extend karo
            for (int oldRemainder = 0; oldRemainder < k; oldRemainder++) {

                if (dp[oldRemainder] > 0) {

                    int newRemainder =
                        (oldRemainder * remainder) % k;

                    newDp[newRemainder] += dp[oldRemainder];
                }
            }

            // Current ending subarrays ko final answer mein add karo
            for (int r = 0; r < k; r++) {
                answer[r] += newDp[r];
            }

            // Current dp next iteration ka previous dp banega
            dp = newDp;
        }

        return answer;
    }
}