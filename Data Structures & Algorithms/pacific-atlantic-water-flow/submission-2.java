class Solution {
    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public void dfs(int[][] h, int row, int col, boolean[][] visited) {
        visited[row][col] = true;

        for (int i = 0; i < dir.length; ++i) {
            int newRow = row + dir[i][0];
            int newCol = col + dir[i][1];

            if (newRow >= 0 && newRow < h.length && newCol >= 0 && newCol < h[0].length && h[newRow][newCol] >= h[row][col] && !visited[newRow][newCol]) {
                dfs(h, newRow, newCol, visited);
            }
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] visitedPO = new boolean[heights.length][heights[0].length];
        boolean[][] visitedAO = new boolean[heights.length][heights[0].length];

        
        for (int i = 0; i < heights[0].length; ++i) {
            dfs(heights, 0, i, visitedPO); // Pacific Ocean
            dfs(heights, heights.length - 1, i, visitedAO); // Atlantic Ocean
        }

        for (int i = 0; i < heights.length; ++i) {
            dfs(heights, i, 0, visitedPO);
            dfs(heights, i, heights[0].length - 1, visitedAO);
        }


        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < heights.length; ++i) {
            for (int j = 0; j < heights[0].length; ++j) {
                if (visitedPO[i][j] && visitedAO[i][j]) {
                    res.add(List.of(i, j));
                }
            }
        }

        return res;
    }
}