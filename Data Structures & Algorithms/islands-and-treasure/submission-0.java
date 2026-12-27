class Solution {
    public record Pair (int x, int y) {}

    public int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public void dfs(int[][] grid, int row, int col) {
        Queue<Pair> q = new ArrayDeque<>();
        int layer = 0;
        q.add(new Pair(row, col));

        while (!q.isEmpty()) {
            int sz = q.size();

            for (int i = 0; i < sz; ++i) {
                Pair p = q.poll();

                // if (grid[p.x()][p.y()] > layer) {
                    grid[p.x()][p.y()] = layer;
                // }

                for (int k = 0; k < dir.length; ++k) {
                    int newRow = p.x() + dir[k][0];
                    int newCol = p.y() + dir[k][1];

                    if (newRow >= 0 && newRow < grid.length
                    && newCol >= 0 && newCol < grid[0].length
                    && grid[newRow][newCol] != -1
                    && grid[newRow][newCol] > layer + 1) {
                        q.add(new Pair(newRow, newCol));
                    }
                }
            }
            
            ++layer;
        }
    }

    public void islandsAndTreasure(int[][] grid) {
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == 0) {
                    dfs(grid, i, j);
                }
            }
        }
    }
}
