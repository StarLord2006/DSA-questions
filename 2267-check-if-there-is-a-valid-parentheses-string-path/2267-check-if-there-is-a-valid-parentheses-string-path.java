class Solution {
    public boolean hasValidPath(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // Total length of every path
        int length = m + n - 1;

        // Valid parentheses string must have even length
        if (length % 2 == 1) {
            return false;
        }

        // First character must be '('
        if (grid[0][0] == ')') {
            return false;
        }

        // Last character must be ')'
        if (grid[m - 1][n - 1] == '(') {
            return false;
        }

        // dp[i][j] stores all possible balances at (i, j)
        boolean[][][] dp = new boolean[m][n][length + 1];

        // Starting cell '(' gives balance 1
        dp[0][0][1] = true;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Starting cell already initialized
                if (i == 0 && j == 0) {
                    continue;
                }

                for (int balance = 0; balance <= length; balance++) {

                    boolean possible = false;

                    // Come from top
                    if (i > 0 && dp[i - 1][j][balance]) {
                        possible = true;
                    }

                    // Come from left
                    if (j > 0 && dp[i][j - 1][balance]) {
                        possible = true;
                    }

                    if (!possible) {
                        continue;
                    }

                    // Update balance using current cell
                    int newBalance;

                    if (grid[i][j] == '(') {
                        newBalance = balance + 1;
                    } else {
                        newBalance = balance - 1;
                    }

                    // Balance can never become negative
                    if (newBalance >= 0 && newBalance <= length) {
                        dp[i][j][newBalance] = true;
                    }
                }
            }
        }

        // At the end, balance must be exactly 0
        return dp[m - 1][n - 1][0];
    }
}