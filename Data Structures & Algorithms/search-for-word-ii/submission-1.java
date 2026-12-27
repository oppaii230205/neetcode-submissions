class Solution {
    class TrieNode {
        TrieNode[] children;
        boolean isWord;

        public TrieNode() {
            children = new TrieNode[26];
            isWord = false;
        }

        public void addWord(String word) {
            TrieNode cur = this;

            for (char c : word.toCharArray()) {
                if (cur.children[c - 'a'] == null) {
                    cur.children[c - 'a'] = new TrieNode();
                }
                cur = cur.children[c - 'a'];
            }

            cur.isWord = true;
        }
    }

    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    public void dfs(char[][] board, TrieNode cur, int row, int col, StringBuilder sb, boolean[][] visited, Set<String> res) {
        if (row < 0 || row == board.length
        || col < 0 || col == board[0].length
        || visited[row][col]
        || cur.children[board[row][col] - 'a'] == null) {
            return;
        }

        visited[row][col] = true;
        sb.append(board[row][col]);
        // System.out.println(sb.toString());
        if (cur.children[board[row][col] - 'a'].isWord) {
            res.add(sb.toString());
        }

        for (int i = 0; i < 4; ++i) {
            dfs(board, cur.children[board[row][col] - 'a'], row + dir[i][0], col + dir[i][1], sb, visited, res);
        }

        visited[row][col] = false;
        sb.deleteCharAt(sb.length() - 1);
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();

        for (String word : words) {
            root.addWord(word);
        }

        boolean[][] visited = new boolean[board.length][board[0].length];
        // for (int i = 0; i < board.length; ++i) {
        //     for (int j = 0; j < board[0].length; ++j) {
        //         visited[i][j] = false;
        //     }
        // }

        Set<String> res = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                dfs(board, root, i, j, sb, visited, res);
            }
        }
        
        return new ArrayList<>(res);
    }
}