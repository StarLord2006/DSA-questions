class Solution {
    public int minimumEffortPath(int[][] heights) {
        int row = heights.length;
        int col = heights[0].length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        pq.offer(new int[] { 0, 0, 0 });
        
        int[][] dist = new int[row][col];

        for (int i = 0; i < row; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        dist[0][0] = 0;
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int r = curr[1];
            int c = curr[2];
            int eff = curr[0];
            if (r == row - 1 && c == col - 1) {
                return eff;
            }
            if (eff > dist[r][c]) continue;
            if (r + 1 < row) {
                int newH = heights[r + 1][c];
                int neweff = Math.max(eff, Math.abs(newH - heights[r][c]));
                if (neweff < dist[r + 1][c]) {
                    dist[r + 1][c] = neweff;
                    pq.offer(new int[] { neweff, r + 1, c });
                }
            }
            if (c + 1 < col) {
                int newH = heights[r][c + 1];
                int neweff = Math.max(eff, Math.abs(newH - heights[r][c]));
                if (neweff < dist[r][c + 1]) {
                    dist[r][c + 1] = neweff;
                    pq.offer(new int[] { neweff, r, c + 1 });
                }

            }
            if (r - 1 >= 0) {
                int newH = heights[r - 1][c];
                int neweff = Math.max(eff, Math.abs(newH - heights[r][c]));
                if (neweff < dist[r - 1][c]) {
                    dist[r - 1][c] = neweff;
                    pq.offer(new int[] { neweff, r - 1, c });
                }

            }
            if (c - 1 >= 0) {
                int newH = heights[r][c - 1];
                int neweff = Math.max(eff, Math.abs(newH - heights[r][c]));
                if (neweff < dist[r][c - 1]) {
                    dist[r][c - 1] = neweff;
                    pq.offer(new int[] { neweff, r, c - 1 });
                }

            }

        }
        return -1;
    }
}