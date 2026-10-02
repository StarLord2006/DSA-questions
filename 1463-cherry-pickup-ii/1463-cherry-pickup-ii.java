class Solution {

    int rows;
    int cols;

    int[][][] dp;

    public int cherryPickup(int[][] grid) {

        rows = grid.length;
        cols = grid[0].length;

        dp = new int[rows][cols][cols];

        // -1 means this state has not been calculated yet
        for (int i = 0; i < rows; i++) {
            for (int j1 = 0; j1 < cols; j1++) {
                for (int j2 = 0; j2 < cols; j2++) {
                    dp[i][j1][j2] = -1;
                }
            }
        }

        return solve(0, 0, cols - 1, grid);
    }

    public int solve(int row, int j1, int j2, int[][] grid) {

        // Out of bounds
        if (j1 < 0 || j1 >= cols || j2 < 0 || j2 >= cols) {
            return 0;
        }

        // If this state is already calculated
        if (dp[row][j1][j2] != -1) {
            return dp[row][j1][j2];
        }

        // Collect cherries from current row
        int cherries = grid[row][j1];

        if (j1 != j2) {
            cherries += grid[row][j2];
        }

        // Last row
        if (row == rows - 1) {
            return dp[row][j1][j2] = cherries;
        }

        int maximum = 0;

        // Try all 9 combinations of next moves
        for (int move1 = -1; move1 <= 1; move1++) {

            for (int move2 = -1; move2 <= 1; move2++) {

                int nextJ1 = j1 + move1;
                int nextJ2 = j2 + move2;

                maximum = Math.max(
                    maximum,
                    solve(row + 1, nextJ1, nextJ2, grid)
                );
            }
        }

        return dp[row][j1][j2] = cherries + maximum;
    }
}