class Solution {
public:
    void backtrack(const vector<int>& num, vector<vector<int>>& res, vector<int>& curr, int index) {
        if (index >= num.size()) {
            res.emplace_back(curr);
            return;
        }

        // 1. Not take
        backtrack(num, res, curr, index + 1);

        // 2. Take
        curr.push_back(num[index]);
        backtrack(num, res, curr, index + 1);
        curr.pop_back();
    }

    vector<vector<int>> subsets(vector<int>& nums) {
       vector<vector<int>> res;
       vector<int> curr;

       backtrack(nums, res, curr, 0);

       return res;
    }
};