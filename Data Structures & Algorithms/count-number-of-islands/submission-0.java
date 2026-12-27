class Solution {
    private int[] dir = {-1, 0, 1, 0, -1};

    public void dfs(char[][] grid, int row, int col) {
        grid[row][col] = '0';

        for (int i = 0; i < 4; ++i) {
            int newRow = row + dir[i];
            int newCol = col + dir[i + 1];

            if (newRow < 0 || newRow >= grid.length || newCol < 0 || newCol >= grid[0].length || grid[newRow][newCol] == '0') {
                continue;
            }

            dfs(grid, newRow, newCol);
        }
    }

    public int numIslands(char[][] grid) {
        int count = 0;

        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[0].length; ++j) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    ++count;
                }
            }
        }

        return count;
    }
}