class Solution {
    private int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public boolean dfsPC(int[][] heights, int row, int col, boolean[][] visited, Map<Pair<Integer, Integer>, Boolean> cache) {
        // if (row < 0 || row == heights.length || col < 0 || col == heights[0].length) {
        //     return false;
        // }

        if (row == 0 || col == 0) {
            return true;
        }

        Pair<Integer, Integer> p = new Pair<>(row, col);
        if (cache.containsKey(p)) {
            return cache.get(p);
        }

        visited[row][col] = true;

        for (int i = 0; i < dir.length; ++i) {
            int newRow = row + dir[i][0];
            int newCol = col + dir[i][1];

            if (newRow < 0 || newRow == heights.length || newCol < 0 || newCol == heights[0].length || heights[newRow][newCol] > heights[row][col] || visited[newRow][newCol]) {
                continue;
            }

            if (dfsPC(heights, newRow, newCol, visited, cache)) {
                visited[row][col] = false;
                cache.put(p, true);
                return true;
            }
        }

        visited[row][col] = false;
        cache.put(p, false);
        return false;  
    }

    public boolean dfsAO(int[][] heights, int row, int col, boolean[][] visited, Map<Pair<Integer, Integer>, Boolean> cache) {
        // if (row < 0 || row == heights.length || col < 0 || col == heights[0].length) {
        //     return false;
        // }

        if (row == heights.length - 1 || col == heights[0].length - 1) {
            return true;
        }

        Pair<Integer, Integer> p = new Pair<>(row, col);
        if (cache.containsKey(p)) {
            return cache.get(p);
        }

        visited[row][col] = true;

        for (int i = 0; i < dir.length; ++i) {
            int newRow = row + dir[i][0];
            int newCol = col + dir[i][1];

            if (newRow < 0 || newRow == heights.length || newCol < 0 || newCol == heights[0].length || heights[newRow][newCol] > heights[row][col] || visited[newRow][newCol]) {
                continue;
            }

            if (dfsAO(heights, newRow, newCol, visited, cache)) {
                visited[row][col] = false;
                cache.put(p, true);
                return true;
            }
        }

        visited[row][col] = false;
        cache.put(p, false);
        return false;  
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[][] visited = new boolean[heights.length][heights[0].length];
        Map<Pair<Integer, Integer>, Boolean> isValidPO = new HashMap<>();
        Map<Pair<Integer, Integer>, Boolean> isValidAO = new HashMap<>();

        for (int i = 0; i < heights.length; ++i) {
            for (int j = 0; j < heights[0].length; ++j) {
                if (dfsPC(heights, i, j, visited, isValidPO) && dfsAO(heights, i, j, visited, isValidAO)) {
                    System.out.println(i + ", " + j);
                    res.add(List.of(i, j));
                }
            }
        }

        return res;
    }
}