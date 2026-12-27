class Solution {
    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public boolean dfs(char[][] board, String word, int r, int c, int cur, boolean[][] visited) {
        if (cur == word.length()) {
            return true;
        }

        if (r < 0 || r == board.length || c < 0 || c == board[0].length || visited[r][c] || board[r][c] != word.charAt(cur)) {
            return false;
        }

        visited[r][c] = true;

        for (int i = 0; i < dir.length; ++i) {
            int newRow = r + dir[i][0];
            int newCol = c + dir[i][1];

            if (dfs(board, word, newRow, newCol, cur + 1, visited)) {
                visited[r][c] = false;
                return true;
            }
        }
        
        visited[r][c] = false;
        return false;
    }

    public boolean exist(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];

        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (dfs(board, word, i, j, 0, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}