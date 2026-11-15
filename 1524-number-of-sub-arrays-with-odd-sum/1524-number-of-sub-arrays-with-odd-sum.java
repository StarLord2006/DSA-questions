
class Solution {
    public int numOfSubarrays(int[] arr) {

        int mod = 1000000007;

        int even = 1;  // Empty prefix sum is even
        int odd = 0;

        int sum = 0;
        int ans = 0;

        for (int i = 0; i < arr.length; i++) {

            // Calculate prefix sum parity
            sum += arr[i];

            if (sum % 2 == 0) {

                // Current prefix is even
                // Odd subarrays are formed with previous odd prefixes
                ans = (ans + odd) % mod;

                even++;
            } 
            else {

                // Current prefix is odd
                // Odd subarrays are formed with previous even prefixes
                ans = (ans + even) % mod;

                odd++;
            }
        }

        return ans;
    }
}
