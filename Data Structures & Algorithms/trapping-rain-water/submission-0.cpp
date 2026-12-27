// O(n) time, O(n) space
// There's another way of O(1) space to solve this problem
class Solution {
public:
    int trap(vector<int>& height) {
        int n = height.size();
        vector<int> maxLeft(n, 0);
        vector<int> maxRight(n, 0);

        for (int i = 1; i < n; ++i) {
            maxLeft[i] = max(maxLeft[i - 1], height[i - 1]);
        }
        
        for (int i = n - 2; i >= 0; --i) {
            maxRight[i] = max(maxRight[i + 1], height[i + 1]);
        }

        int res = 0;
        for (int i = 1; i < n - 1; ++i) { // We can skip/omit/overlook the first and last element
            res += max(0, min(maxLeft[i], maxRight[i]) - height[i]); // we do not want negative number
        }

        return res;
    }
};