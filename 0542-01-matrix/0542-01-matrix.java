class Solution {
    public int[][] updateMatrix(int[][] mat) {

        int rows = mat.length;
        int cols = mat[0].length;

        int[][] ans = new int[rows][cols];
        boolean[][] vis = new boolean[rows][cols];

        Queue<int[]> q = new LinkedList<>();

        // Add all 0's to the queue
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (mat[i][j] == 0) {
                    q.offer(new int[]{i, j});
                    vis[i][j] = true;
                }
            }
        }

        int diff = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                ans[r][c] = diff;

                // Up
                if (r - 1 >= 0 && !vis[r - 1][c]) {
                    vis[r - 1][c] = true;
                    q.offer(new int[]{r - 1, c});
                }

                // Down
                if (r + 1 < rows && !vis[r + 1][c]) {
                    vis[r + 1][c] = true;
                    q.offer(new int[]{r + 1, c});
                }

                // Left
                if (c - 1 >= 0 && !vis[r][c - 1]) {
                    vis[r][c - 1] = true;
                    q.offer(new int[]{r, c - 1});
                }

                // Right
                if (c + 1 < cols && !vis[r][c + 1]) {
                    vis[r][c + 1] = true;
                    q.offer(new int[]{r, c + 1});
                }
            }

            diff++;
        }

        return ans;
    }
}