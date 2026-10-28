class Solution {
    public int minCost(int[][] grid) {
        
    


        int rows = grid.length;
        int cols = grid[0].length;

        Set<Integer>[][] dp = new HashSet[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                dp[i][j] = new HashSet<>();
            }
        }

        dp[0][0].add(grid[0][0]);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i > 0) {
                    for (int xor : dp[i - 1][j]) {
                        dp[i][j].add(xor ^ grid[i][j]);
                    }
                }

                if (j > 0) {
                    for (int xor : dp[i][j - 1]) {
                        dp[i][j].add(xor ^ grid[i][j]);
                    }
                }
            }
        }

        int answer = Integer.MAX_VALUE;

        for (int xor : dp[rows - 1][cols - 1]) {
            answer = Math.min(answer, xor);
        }

        return answer;
    }
}