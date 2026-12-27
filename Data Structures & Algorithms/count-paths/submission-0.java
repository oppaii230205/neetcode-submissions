class Solution {
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        for (int i = 0; i < n; ++i) {
            row[i] = 1;
        }

        for (int i = 1; i < m; ++i) {
            int[] newRow = new int[n];
            newRow[0] = row[0];
            for (int j = 1; j < n; ++j) {
                newRow[j] = row[j] + newRow[j - 1];
            }
            row = newRow;
        }

        return row[n - 1];
    }
}