class Solution {
    public boolean isValidRow(char[][] board, int row) {
        boolean[] existed = new boolean[10];

        for (int j = 0; j < 9; ++j) {
            if (board[row][j] == '.') {
                continue;
            }

            if (existed[board[row][j] - '0']) {
                return false;
            }
            existed[board[row][j] - '0'] = true;
        }

        return true;
    }

    public boolean isValidColumn(char[][] board, int col) {
        boolean[] existed = new boolean[10];

        for (int i = 0; i < 9; ++i) {
            if (board[i][col] == '.') {
                continue;
            }

            if (existed[board[i][col] - '0']) {
                return false;
            }
            existed[board[i][col] - '0'] = true;
        }

        return true;
    }

    public boolean isValidSubgrid(char[][] board, int startRow, int startCol) {
        boolean[] existed = new boolean[10];

        for (int i = startRow; i < startRow + 3; ++i) {
            for (int j = startCol; j < startCol + 3; ++j) {
                if (board[i][j] == '.') {
                    continue;
                }

                if (existed[board[i][j] - '0']) {
                    return false;
                }
                existed[board[i][j] - '0'] = true;
            }
        }

        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        // Check row
        for (int i = 0; i < 9; ++i) {
            if (!isValidRow(board, i)) {
                return false;
            }
        }

        // Check column
        for (int j = 0; j < 9; ++j) {
            if (!isValidColumn(board, j)) {
                return false;
            }
        }

        // Check sub-grid
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!isValidSubgrid(board, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }
}
