class Solution {
    public int maxProduct(int[] nums) {
        int curMax = 1;
        int curMin = 1;

        int max = nums[0];

        for (int i = 0; i < nums.length; ++i) {
            max = Math.max(max, nums[i]);

            if (nums[i] == 0) {
                curMax = 1;
                curMin = 1;
            }
            else {
                int newMax = Math.max(curMax * nums[i], Math.max(curMin * nums[i], nums[i]));
                int newMin = Math.min(curMax * nums[i], Math.min(curMin * nums[i], nums[i]));

                curMax = newMax;
                curMin = newMin;
                max = Math.max(max, curMax);
            }
        }

        return max;
    }
}
