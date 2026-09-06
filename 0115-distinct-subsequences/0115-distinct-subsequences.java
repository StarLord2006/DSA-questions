class Solution {
    Integer[][] dp;

    public int numDistinct(String s, String t) {
        dp = new Integer[s.length()][t.length()];
        return solve(0, 0, s, t);
    }

    int solve(int i, int j, String s, String t) {

        if (j == t.length()) return 1;
        if (i == s.length()) return 0;

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int skip = solve(i + 1, j, s, t);

        int take = 0;

        if (s.charAt(i) == t.charAt(j)) {
            take = solve(i + 1, j + 1, s, t);
        }

        return dp[i][j] = take + skip;
    }
}