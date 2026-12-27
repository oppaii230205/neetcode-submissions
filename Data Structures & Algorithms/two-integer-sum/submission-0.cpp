class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        unordered_map<int, int> mp; // (num, lastIndex). Why lastIndex? We assume that there's exactly one solution, and we traverse left to right.

        for (int i = 0; i < nums.size(); ++i) {
            mp[nums[i]] = i;
        }

        for (int i = 0; i < nums.size(); ++i) {
            if (mp[target - nums[i]] > 0) {
                if (nums[i] != target - nums[i]) {
                    return {i, mp[target - nums[i]]};
                }
                else {
                    if (mp[target - nums[i]] != i) {
                        return {i, mp[target - nums[i]]};
                    }
                }
            }
        }

        return {}; // Never reach this
    }
};