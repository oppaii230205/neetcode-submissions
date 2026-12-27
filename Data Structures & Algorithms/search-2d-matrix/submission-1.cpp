class Solution {
public:
    int valueAt(vector<vector<int>>& matrix, int pos) {
        // int m = matrix.size();
        // int n = matrix[0].size();

        int rowIdx = pos / matrix[0].size();
        int colIdx = pos % matrix[0].size();

        return matrix[rowIdx][colIdx];
    }

    int binarySearch(vector<vector<int>>& nums, int target, int left, int right) {
        if (left > right)
            return -1;
        
        int mid = (left + right) / 2;

        if (target < valueAt(nums, mid))
            return binarySearch(nums, target, left, mid - 1);
        else if (target > valueAt(nums, mid))
            return binarySearch(nums, target, mid + 1, right);
        else
            return mid;
    }

    bool searchMatrix(vector<vector<int>>& matrix, int target) {
        int m = matrix.size();
        int n = matrix[0].size();
        
        return binarySearch(matrix, target, 0, m * n - 1) != -1;
    }
};
