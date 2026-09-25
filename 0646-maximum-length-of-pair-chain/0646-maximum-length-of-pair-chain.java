import java.util.Arrays;

class Solution {

    public int findLongestChain(int[][] pairs) {

        // Sort pairs by their ending value
        Arrays.sort(pairs, (a, b) -> a[1] - b[1]);

        int count = 0;

        // Initially, no pair is selected
        int lastEnd = Integer.MIN_VALUE;

        for (int i = 0; i < pairs.length; i++) {

            int left = pairs[i][0];
            int right = pairs[i][1];

            // Check if current pair can follow the previous pair
            if (left > lastEnd) {

                // Select the current pair
                count++;

                // Update the ending value
                lastEnd = right;
            }
        }

        return count;
    }
}