class Solution {
    int MOD = 1_000_000_007;
    int m, n;
    int[][] grid;
    int[][][] memo;

    public int uniquePaths(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;

        memo = new int[m][n][2];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                memo[i][j][0] = -2;
                memo[i][j][1] = -2;
            }
        }

        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (dp[i][j] == 0) {
                    continue;
                }

                // Try moving right
                if (j + 1 < n) {
                    int destination = move(i, j + 1, 0);

                    if (destination != -1) {
                        int x = destination / n;
                        int y = destination % n;

                        dp[x][y] = (int) (
                            (dp[x][y] + (long) dp[i][j]) % MOD
                        );
                    }
                }

                // Try moving down
                if (i + 1 < m) {
                    int destination = move(i + 1, j, 1);

                    if (destination != -1) {
                        int x = destination / n;
                        int y = destination % n;

                        dp[x][y] = (int) (
                            (dp[x][y] + (long) dp[i][j]) % MOD
                        );
                    }
                }
            }
        }

        return dp[m - 1][n - 1];
    }

    // Returns the final non-mirror cell reached.
    // -1 means the path goes outside the grid.
    int move(int i, int j, int dir) {

        if (i >= m || j >= n) {
            return -1;
        }

        if (grid[i][j] == 0) {
            return i * n + j;
        }

        if (memo[i][j][dir] != -2) {
            return memo[i][j][dir];
        }

        int destination;

        if (dir == 0) {
            // Entered mirror while moving right.
            // Reflection sends robot down.
            destination = move(i + 1, j, 1);
        } else {
            // Entered mirror while moving down.
            // Reflection sends robot right.
            destination = move(i, j + 1, 0);
        }

        memo[i][j][dir] = destination;

        return destination;
    }
}