import java.util.*;

class Solution {
    public int closedIsland(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int count = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) {
                    if (bfs(grid, i, j)) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    boolean bfs(int[][] grid, int i, int j) {
        int r = grid.length;
        int c = grid[0].length;
        boolean closed = true;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});
        grid[i][j] = 1;

        int[][] dir = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        while (!q.isEmpty()) {
            int[] del = q.poll();
            int rr = del[0];
            int cc = del[1];

            if (rr == 0 || cc == 0 ||
                rr == r - 1 || cc == c - 1) {
                closed = false;
            }

            for (int[] d : dir) {
                int nr = rr + d[0];
                int nc = cc + d[1];

                if (nr >= 0 && nr < r &&
                    nc >= 0 && nc < c &&
                    grid[nr][nc] == 0) {

                    grid[nr][nc] = 1;
                    q.offer(new int[]{nr, nc});
                }
            }
        }

        return closed;
    }
}