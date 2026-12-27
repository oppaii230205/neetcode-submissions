class Solution {
    int[] directions = {-1, 0, 1, 0, -1};

    public void dfs(char[][] board, int row, int col) {
        if (row < 0 || row >= board.length) {
            return;
        }    

        if (col < 0 || col >= board[0].length) {
            return;
        }

        if (board[row][col] != 'O') {
            return;
        }
    
        board[row][col] = '@'; // special character

        for (int i = 0; i < 4; ++i) {
            int newRow = row + directions[i];
            int newCol = col + directions[i + 1];

            // if (board[newRow][newCol] == 'O') { // still work, we'll check when visit node
                dfs(board, newRow, newCol);
            // }
        }
    }

    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        // Explore non-surrounded region
        for (int j = 0; j < n; ++j) {
            if (board[0][j] == 'O') {
                dfs(board, 0, j);
            }
        }

        for (int j = 0; j < n; ++j) {
            if (board[m - 1][j] == 'O') {
                dfs(board, m - 1, j);
            }
        }


        for (int i = 0; i < m; ++i) {
            if (board[i][0] == 'O') {
                dfs(board, i, 0);
            }
        }

        for (int i = 0; i < m; ++i) {
            if (board[i][n - 1] == 'O') {
                dfs(board, i, n - 1);
            }
        }

        // Transform to result
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (board[i][j] == '@') {
                    board[i][j] = 'O';
                }
                else {
                    board[i][j] = 'X';
                }
            }
        }
    }
}