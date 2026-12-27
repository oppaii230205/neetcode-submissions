// Naive solution with set :)
class Solution {
public:
    void backtrack(const vector<int>& nums, set<vector<int>>& res, vector<int> cur, int index) {
        if (index >= nums.size()) {
            sort(cur.begin(), cur.end());
            res.insert(cur);
            return;
        }

        backtrack(nums, res, cur, index + 1);
        
        cur.push_back(nums[index]);
        backtrack(nums, res, cur, index + 1);
        
    }

    vector<vector<int>> subsetsWithDup(vector<int>& nums) {
        set<vector<int>> res;
        vector<int> cur;
        backtrack(nums, res, cur, 0);
        
        vector<vector<int>> ans(res.begin(), res.end());

        return ans;
    }
};