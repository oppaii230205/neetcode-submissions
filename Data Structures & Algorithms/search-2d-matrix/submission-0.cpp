class Solution {
public:
    int binarySearch(const vector<int>& nums, int target, int left, int right) {
        if (left > right)
            return -1;
        
        int mid = (left + right) / 2;

        if (target < nums[mid])
            return binarySearch(nums, target, left, mid - 1);
        else if (target > nums[mid])
            return binarySearch(nums, target, mid + 1, right);
        else
            return mid;
    }

    bool searchMatrix(vector<vector<int>>& matrix, int target) {
        vector<int> a;
        int m = matrix.size();
        int n = matrix[0].size();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a.push_back(matrix[i][j]);
            }
        }

        return binarySearch(a, target, 0, a.size() - 1) != -1;
    }
};
