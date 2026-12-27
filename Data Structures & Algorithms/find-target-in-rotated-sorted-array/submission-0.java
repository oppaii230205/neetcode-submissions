class Solution {
    public int binarySearch(int[] nums, int target) {
        int res = -1;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left + 1) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[right]) { // sorted
                if (nums[mid] < target) {
                    left = mid + 1;
                }
                else if (nums[mid] > target) {
                    right = mid - 1;
                }
                else {
                    return mid;
                }
            }
            else {  // rotated
                // 3 case: left is sorted; right is sorted, both is sorted (special case)
                if (nums[left] <= nums[mid > left ? mid - 1 : mid]) { // left is sorted
                    if (target >= nums[left] && target <= nums[mid > left ? mid - 1 : mid]) {
                        right = mid - 1;
                    }
                    else {
                        left = mid + 1;
                    }
                }
                else { // right is sorted
                    if (target >= nums[mid < right ? mid + 1 : mid] && target <= nums[right]) {
                        left = mid + 1;
                    }
                    else {
                        right = mid - 1;
                    }
                }
            }
        }

        return res;
    }

    public int search(int[] nums, int target) {
       return binarySearch(nums, target);
    }
}