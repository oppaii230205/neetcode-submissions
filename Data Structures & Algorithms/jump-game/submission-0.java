class Solution {
    public boolean canJump(int[] nums) {
        if (nums.length == 1) {
            return true;
        }

        int maxIdx = nums[0];
        int i = 1;

        while (i < nums.length && i <= maxIdx) {
            maxIdx = Math.max(maxIdx, i + nums[i]);

            if (maxIdx >= nums.length - 1) {
                return true;
            }
            ++i;
        }

        return false;
    }
}