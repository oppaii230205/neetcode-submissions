// 3 solution:
// 1. HashSet: O(n) time, O(n) space
// 2. XOR: O(n) time, O(1) space
// 3. Sum: O(n) time, O(1) space

class Solution {
    public int missingNumber(int[] nums) {
        int res = 0;
        int n = nums.length;
        for (int i = 0; i <= n; ++i) {
            res ^= i;
        }

        for (int num : nums) {
            res ^= num;
        }

        return res;
    }
}