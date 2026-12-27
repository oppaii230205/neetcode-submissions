// Good solution
class Solution {
public:
    void backtrack(const vector<int>& nums, vector<vector<int>>& res, vector<int>& cur, int index) {
        if (index >= nums.size()) {
            res.push_back(cur);
            return;
        }

        // All subset that includes nums[i]
        cur.push_back(nums[index]);
        backtrack(nums, res, cur, index + 1);
        cur.pop_back();

        // All subset that not includes nums[i]
        while (index + 1 < nums.size() && nums[index + 1] == nums[index]) {
            ++index;
        }
        backtrack(nums, res, cur, index + 1);
    }

    vector<vector<int>> subsetsWithDup(vector<int>& nums) {
        vector<vector<int>> res;
        vector<int> cur;
        sort(nums.begin(), nums.end());

        backtrack(nums, res, cur, 0);
        return res;
    }
};