import java.util.*;

class Solution {
    public int countIslands(int[][] grid, int k) {
        int rows = grid.length;
        int cols = grid[0].length;
        int answer = 0;

        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] > 0) {
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[]{i, j});

                    long sum = 0;
                    sum += grid[i][j];
                    grid[i][j] = 0;

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int row = cell[0];
                        int col = cell[1];

                        for (int[] direction : directions) {
                            int newRow = row + direction[0];
                            int newCol = col + direction[1];

                            if (newRow >= 0 && newRow < rows &&
                                newCol >= 0 && newCol < cols &&
                                grid[newRow][newCol] > 0) {

                                sum += grid[newRow][newCol];
                                grid[newRow][newCol] = 0;

                                queue.offer(new int[]{newRow, newCol});
                            }
                        }
                    }

                    if (sum % k == 0) {
                        answer++;
                    }
                }
            }
        }

        return answer;
    }
}