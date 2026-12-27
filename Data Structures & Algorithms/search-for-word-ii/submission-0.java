// Time: O(words.length * 4^(m*n))
class Solution {
    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public boolean dfs(char[][] board, String word, int row, int col, int cur, boolean[][] visited) {
        if (cur == word.length()) {
            return true;
        }

        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }

        if (board[row][col] != word.charAt(cur)) {
            return false;
        }

        if (visited[row][col]) {
            return false;
        }

        visited[row][col] = true;

        for (int i = 0; i < 4; ++i) {
            int newRow = row + dir[i][0];
            int newCol = col + dir[i][1];

            if (dfs(board, word, newRow, newCol, cur + 1, visited)) {
                return true;
            }
        }

        visited[row][col] = false;
        return false;
    }

    public boolean isFound(char[][] board, String word) {
        boolean[][] visited = new boolean[board.length][board[0].length];

        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                if (dfs(board, word, i, j, 0, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> res = new ArrayList(words.length);

        for (String word : words) {
            if (isFound(board, word)) {
                res.add(word);
            }
        }

        return res;
    }
}