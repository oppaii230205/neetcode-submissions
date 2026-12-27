class Solution {
    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];

        int minTime = grid[0][0];
        PriorityQueue<Pair<Integer, Integer>> pq = new PriorityQueue<>((p1, p2) -> {
            return grid[p1.getKey()][p1.getValue()] - grid[p2.getKey()][p2.getValue()];
        });
        pq.add(new Pair<>(0, 0));
        visited[0][0] = true;

        while (true) {
            Pair<Integer, Integer> p = pq.poll();
            int curRow = p.getKey();
            int curCol = p.getValue();

            minTime = Math.max(minTime, grid[curRow][curCol]);

            if (curRow == n - 1 && curCol == n - 1) {
                break;
            }

            for (int i = 0; i < dir.length; ++i) {
                int newRow = curRow + dir[i][0];
                int newCol = curCol + dir[i][1];

                if (newRow >= 0 && newRow < n
                && newCol >= 0 && newCol < n
                && !visited[newRow][newCol]) {
                    pq.add(new Pair<>(newRow, newCol));
                    visited[newRow][newCol] = true;
                }
            }
        }

        return minTime;
    }
}