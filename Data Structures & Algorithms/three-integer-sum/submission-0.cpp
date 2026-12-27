class Solution {
public:
    vector<vector<int>> threeSum(vector<int>& nums) {
        std::sort(nums.begin(), nums.end());

        vector<vector<int>> res;

        for (int i = 0; i < nums.size(); ++i) {
            // Ensure unique triplets
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Two-pointer
            int left = i + 1;
            int right = nums.size() - 1;

            while (left < right) {
                int threeSum = nums[i] + nums[left] + nums[right];

                if (threeSum > 0) {
                    right--;
                }
                else if (threeSum < 0) {
                    left++;
                }
                else {
                    res.push_back({nums[i], nums[left], nums[right]});

                    // Next
                    left++;
                    while (left < nums.size() && nums[left] == nums[left - 1]) {
                        left++;
                    }
                }
            }
        }

        return res;
    }
};