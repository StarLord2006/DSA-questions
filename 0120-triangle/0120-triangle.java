class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {

        Integer[][] dp = new Integer[triangle.size()][];

        for (int i = 0; i < triangle.size(); i++) {
            dp[i] = new Integer[i + 1];
        }

        return rec(triangle, dp, 0, 0);
    }

    int rec(List<List<Integer>> triangle, Integer[][] dp, int r, int c) {

        // Last row
        if (r == triangle.size() - 1) {
            return triangle.get(r).get(c);
        }

        // Already calculated
        if (dp[r][c] != null) {
            return dp[r][c];
        }

        int down = rec(triangle, dp, r + 1, c);

        int right = rec(triangle, dp, r + 1, c + 1);

        return dp[r][c] =
                triangle.get(r).get(c) + Math.min(down, right);
    }
}