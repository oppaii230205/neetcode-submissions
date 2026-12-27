class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                visited[i][j] = false;
            }
        }

        int[][] dir = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        List<Integer> res = new ArrayList<>(m * n);

        int i = 0;
        int curDir = 0;
        int row = 0;
        int col = 0;
        while (i < m * n) {
            res.add(matrix[row][col]);
            visited[row][col] = true;
            
            int newRow = row + dir[curDir][0];
            int newCol = col + dir[curDir][1];

            if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n &&!visited[newRow][newCol]) {
                row = newRow;
                col = newCol;
            }
            else {
                curDir++;
                curDir %= 4;

                row = row + dir[curDir][0];
                col = col + dir[curDir][1];
            }

            ++i;
        }
        
        return res;
    }
}