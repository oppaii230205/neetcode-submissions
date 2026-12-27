class Solution {
    public int binarySearch(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            if (left == right) {
                return nums[left];
            }

            int mid = left + (right - left + 1) / 2;
            // 2 part: left -> mid - 1 | mid -> right
            int minLeft = Math.min(nums[left], nums[mid - 1]);
            int minRight = Math.min(nums[mid], nums[right]);

            if (minLeft <= minRight) {
                right = mid - 1;
            }
            else {
                left = mid;
            }
        }

        return -1; // never reach
    }

    public int findMin(int[] nums) {
        return binarySearch(nums);
    }
}