class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        int res = 0;
        int[] dp = new int[n - 1];
        
        // n - 1 element, start at 0
        for (int i = 0; i < n - 1; ++i) {
            dp[i] = 0;
        }
        dp[0] = nums[0];
        if (n - 1 > 1) {
            dp[1] = Math.max(nums[0], nums[1]);
        }

        for (int i = 2; i < n - 1; ++i) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        res = dp[n - 2];

        // n - 1 element, start at 1
        for (int i = 0; i < n - 1; ++i) {
            dp[i] = 0;
        }
        dp[0] = nums[1];
        if (n - 1 > 1) {
            dp[1] = Math.max(nums[1], nums[2]);
        }

        for (int i = 2; i < n - 1; ++i) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i + 1]); // at dp[i] is nums[i + 1]
        }

        res = Math.max(res, dp[n - 2]);
        return res;
    }
}