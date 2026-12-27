class Solution {
    public List<String> generateResult(int[] cols) {
        int n = cols.length;
        List<String> res = new ArrayList<>();

        for (int i = 0; i < n; ++i) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; ++j) {
                if (j != cols[i]) {
                    sb.append(".");
                }
                else {
                    sb.append("Q");
                }
            }

            res.add(sb.toString());
        }

        return res;
    }

    public boolean isValid(int row, int[] cols) {
        // We have ensure no conflict at rows and cols, so we only need to check diagonals
        // check from 0 -> row - 1 queens
        for (int i = 0; i <= row - 1; ++i) {
            int diff = row - i;

            if (cols[row] == cols[i] - diff || cols[row] == cols[i] + diff) {
                return false;
            }
        }

        return true;
    }

    public void backtrack(int row, int n, int[] cols, boolean[] used, List<List<String>> res) {
        if (row == n) {
            res.add(generateResult(cols));
            return;
        }

        for (int i = 0; i < n; ++i) {
            if (!used[i]) {
                cols[row] = i;
                used[i] = true;
                if (isValid(row, cols)) {
                    backtrack(row + 1, n, cols, used, res);
                }
                cols[row] = -1;
                used[i] = false;
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        // Arrange queens by row, so store value of the col at each row
        int[] cols = new int[n];

        // Mark the column as 'used'
        boolean[] used = new boolean[n];

        for (int i = 0; i < n; ++i) {
            cols[i] = -1;
            used[i] = false;
        }

        List<List<String>> res = new ArrayList<>();

        backtrack(0, n, cols, used, res);

        return res;
    }
}