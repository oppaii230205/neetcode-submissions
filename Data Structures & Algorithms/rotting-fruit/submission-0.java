class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int countFresh = 0;

        Queue<Pair<Integer, Integer>> q = new ArrayDeque<>();

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    countFresh++;
                }
                else if (grid[i][j] == 2) {
                    q.add(new Pair<>(i, j));
                }
            }
        }

        if (countFresh == 0) {
            return 0;
        }

        int[] dir = {-1, 0, 1, 0, -1};
        int mins = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size > 0) {
                int row = q.peek().getKey();
                int col = q.peek().getValue();
                q.poll();
                
                if (grid[row][col] == 1) {
                    grid[row][col] = 2;
                    --countFresh;

                    if (countFresh == 0) {
                        return mins;
                    }
                }

                for (int i = 0; i < 4; ++i) {
                    int newRow = row + dir[i];
                    int newCol = col + dir[i + 1];

                    if (newRow < 0 || newRow >= m || newCol < 0 || newCol >= n || grid[newRow][newCol] != 1) {
                        continue;
                    }
                    q.add(new Pair<>(newRow, newCol));    
                }

                --size;
            }

            ++mins;
        }

        return -1;
    }
}