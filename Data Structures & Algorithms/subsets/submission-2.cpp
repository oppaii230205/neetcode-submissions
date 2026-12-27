// C3: Use the same mechanism of increasing the bitstring -> do not need to use recursive anymore.
class Solution {
public:
    vector<vector<int>> subsets(vector<int>& nums) {
        int n = nums.size();
        vector<bool> bits(n, false); // false -> 0, true -> 1

        vector<vector<int>> res;
        while (true) {
            // A result has been created
            vector<int> curr;
            for (int i = 0; i < n; ++i) {
                if (bits[i]) {
                    curr.push_back(nums[i]);
                }
            }
            res.emplace_back(std::move(curr));

            // Next combination
            int index = n - 1;
            while (index >= 0 && bits[index] == true) {
                index--;
            }
            if (index < 0) { /// [1, 1, 1]
                break;
            }

            bits[index] = true;
            for (int i = index + 1; i < n; ++i) {
                bits[i] = false;
            }
        }

        return res;
    }
};