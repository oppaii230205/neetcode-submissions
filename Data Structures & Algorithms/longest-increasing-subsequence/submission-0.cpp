// DP Solution
// O(n^2) time
class Solution {
public:
    int lengthOfLIS(vector<int>& nums) {
        int n = nums.size();

        vector<int> lis(n, 1);

        for (int i = n - 2; i >= 0; --i) {
            lis[i] = 1;

            for (int j = i + 1; j < n; ++j) {
                if (nums[i] < nums[j]) {
                    lis[i] = max(lis[i], 1 + lis[j]);
                }
            }
        }

        int res = 0;
        for (int i = 0; i < n; ++i) {
            res = max(res, lis[i]);
        }

        return res;
    }
};