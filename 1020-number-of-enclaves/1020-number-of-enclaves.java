class Solution {

    int rows, cols;

    public int numEnclaves(int[][] board) {

        rows = board.length;
        cols = board[0].length;

        // Boundary DFS
        for (int i = 0; i < rows; i++) {

            if (board[i][0] == 1)
                dfs(board, i, 0);

            if (board[i][cols - 1] == 1)
                dfs(board, i, cols - 1);
        }

        for (int j = 0; j < cols; j++) {

            if (board[0][j] == 1)
                dfs(board, 0, j);

            if (board[rows - 1][j] == 1)
                dfs(board, rows - 1, j);
        }

        int count = 0;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (board[i][j] == 1)
                    count++;
            }
        }

        return count;
    }

    void dfs(int[][] board, int r, int c) {

        if (r < 0 || c < 0 || r >= rows || c >= cols || board[r][c] == 0)
            return;

        board[r][c] = 0;

        dfs(board, r - 1, c);
        dfs(board, r + 1, c);
        dfs(board, r, c - 1);
        dfs(board, r, c + 1);
    }
}