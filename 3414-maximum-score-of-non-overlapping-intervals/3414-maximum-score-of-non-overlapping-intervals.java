import java.util.*;

class Solution {

    // dp[index][count]
    // stores the best answer starting from 'index'
    // when 'count' intervals have already been selected
    Node[][] dp;

    class Node {
        long score;
        int[] indices;

        Node(long score, int[] indices) {
            this.score = score;
            this.indices = indices;
        }
    }

    public int[] maximumWeight(List<List<Integer>> intervals) {

        int n = intervals.size();

        // arr[i] = {left, right, weight, originalIndex}
        int[][] arr = new int[n][4];

        for (int i = 0; i < n; i++) {
            arr[i][0] = intervals.get(i).get(0);
            arr[i][1] = intervals.get(i).get(1);
            arr[i][2] = intervals.get(i).get(2);
            arr[i][3] = i;
        }

        // Sort by starting point
        Arrays.sort(arr, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(a[1], b[1]);
        });

        dp = new Node[n][5];

        return rec(arr, 0, 0).indices;
    }

    Node rec(int[][] arr, int index, int count) {

        // We can select at most 4 intervals
        if (index == arr.length || count == 4) {
            return new Node(0, new int[0]);
        }

        // Already calculated
        if (dp[index][count] != null) {
            return dp[index][count];
        }

        // -------------------------
        // OPTION 1: Skip interval
        // -------------------------

        Node skip = rec(arr, index + 1, count);

        // -------------------------
        // OPTION 2: Take interval
        // -------------------------

        int nextIndex = findNext(arr, index);

        Node next = rec(arr, nextIndex, count + 1);

        long takeScore = arr[index][2] + next.score;

        // Add current interval's ORIGINAL index
        int[] takeIndices = new int[next.indices.length + 1];

        takeIndices[0] = arr[index][3];

        for (int i = 0; i < next.indices.length; i++) {
            takeIndices[i + 1] = next.indices[i];
        }

        // Sort because final answer must be
        // lexicographically compared by original indices
        Arrays.sort(takeIndices);

        Node take = new Node(takeScore, takeIndices);

        // Choose the better answer
        dp[index][count] = better(take, skip);

        return dp[index][count];
    }

    // Find first interval whose left > current right
    //
    // Important:
    // [1,3] and [3,5] overlap
    // so we need left > right, NOT left >= right
    int findNext(int[][] arr, int index) {

        int currentRight = arr[index][1];

        int low = index + 1;
        int high = arr.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid][0] > currentRight) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Compare two possible answers
    Node better(Node a, Node b) {

        // First priority: maximum score
        if (a.score > b.score) {
            return a;
        }

        if (b.score > a.score) {
            return b;
        }

        // Same score:
        // choose lexicographically smaller indices
        if (isLexicographicallySmaller(a.indices, b.indices)) {
            return a;
        }

        return b;
    }

    boolean isLexicographicallySmaller(int[] a, int[] b) {

        int length = Math.min(a.length, b.length);

        for (int i = 0; i < length; i++) {

            if (a[i] < b[i]) {
                return true;
            }

            if (a[i] > b[i]) {
                return false;
            }
        }

        // If one is a prefix of the other,
        // shorter array is lexicographically smaller
        return a.length < b.length;
    }
}