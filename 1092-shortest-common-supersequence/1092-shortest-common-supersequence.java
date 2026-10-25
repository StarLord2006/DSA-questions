class Solution {
    public String shortestCommonSupersequence(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];

        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return build(s1, s2, s1.length(), s2.length(), dp);
    }

    String build(String s1, String s2, int i, int j, int[][] dp) {
        if (i == 0) {
            return s2.substring(0, j);
        }

        if (j == 0) {
            return s1.substring(0, i);
        }

        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
            return build(s1, s2, i - 1, j - 1, dp)
                    + s1.charAt(i - 1);
        }

        if (dp[i - 1][j] > dp[i][j - 1]) {
            return build(s1, s2, i - 1, j, dp)
                    + s1.charAt(i - 1);
        }

        return build(s1, s2, i, j - 1, dp)
                + s2.charAt(j - 1);
    }
}