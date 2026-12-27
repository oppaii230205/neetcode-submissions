class Solution {
public:
    void setZeroes(vector<vector<int>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();

        // Check those
        bool firstRow = false;
        bool lastRow = false;
        bool firstCol = false;
        bool lastCol = false;

        // First row
        for (int j = 0; j < n; ++j) {
            if (matrix[0][j] == 0) {
                firstRow = true;
                break;
            }
        }

        // Last row
        for (int j = 0; j < n; ++j) {
            if (matrix[m - 1][j] == 0) {
                lastRow = true;
                break;
            }
        }

        // First col
        for (int i = 0; i < m; ++i) {
            if (matrix[i][0] == 0) {
                firstCol = true;
                break;
            }
        }

        // Last col
        for (int i = 0; i < m; ++i) {
            if (matrix[i][n - 1] == 0) {
                lastCol = true;
                break;
            }
        }



        // other Row
        for (int i = 1; i < m - 1; ++i) {
            for (int j = 0; j < n; ++j) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    break;
                }
            }
        }

        // other Col
        for (int j = 1; j < n - 1; ++j) {
            for (int i = 0; i < m; ++i) {
                if (matrix[i][j] == 0) {
                    matrix[0][j] = 0;
                    break;
                }
            }
        }

        // Process
        // Row
        for (int i = 1; i < m - 1; ++i) {
            if (matrix[i][0] == 0) {
                for (int j = 0; j < n; ++j) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Col
        for (int j = 1; j < n - 1; ++j) {
            if (matrix[0][j] == 0) {
                for (int i = 0; i < m; ++i) {
                    matrix[i][j] = 0;
                }
            }
        }

        // special 4
        if (firstRow) {
            for (int j = 0; j < n; ++j) {
                matrix[0][j] = 0;
            }
        }

        if (firstCol) {
            for (int i = 0; i < m; ++i) {
                matrix[i][0] = 0;
            }
        }

        if (lastRow) {
            for (int j = 0; j < n; ++j) {
                matrix[m - 1][j] = 0;
            }
        }

        if (lastCol) {
            for (int i = 0; i < m; ++i) {
                matrix[i][n - 1] = 0;
            }
        }
        
    }
};