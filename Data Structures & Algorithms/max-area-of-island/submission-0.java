class Solution {
    private int[] directions = {-1, 0, 1, 0, -1};

    public int findArea(int[][] grid, int row, int col) {
        int res = 0;
        Queue<Pair<Integer, Integer>> q = new LinkedList<>();
        q.add(new Pair<>(row, col));
        
        while (!q.isEmpty()) {
            Pair<Integer, Integer> pair = q.poll();
            int curRow = pair.getKey();
            int curCol = pair.getValue();
            grid[curRow][curCol] = 0; // reset to 0 to avoid mutiple checks
            ++res;

            // 4 directions
            for (int i = 0; i < 4; ++ i) {
                int nextRow = curRow + directions[i];
                int nextCol = curCol + directions[i + 1];

                if (nextRow >= 0 &&
                nextRow < grid.length &&
                nextCol >= 0 &&
                nextCol < grid[0].length &&
                grid[nextRow][nextCol] == 1) {
                    q.add(new Pair<>(nextRow, nextCol));
                    grid[nextRow][nextCol] = 0;
                }
            }
        }

        return res;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int res = 0;

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    res = Math.max(res, findArea(grid, i, j));
                    System.out.println(res);
                }
            }
        }

        return res;
    }
}