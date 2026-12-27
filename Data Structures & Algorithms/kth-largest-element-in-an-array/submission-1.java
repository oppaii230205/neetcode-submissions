// Method 1: Heap (O(nlogn))
// Method 2: Quick Select (O(n) average, O(n^2) worst case)
class Solution {
    public void swap(int[] nums, int idx1, int idx2) {
        int temp = nums[idx1];
        nums[idx1] = nums[idx2];
        nums[idx2] = temp;
    }

    public int quickSelect(int[] nums, int k, int left, int right) {
        // if (left > right) {
        //     return -1;
        // }

        Random r = new Random();

        int pivot = left + r.nextInt(right - left + 1);

        // System.out.println(left + " - " + right + ", pivotIdx: " + pivot + " pivotValue: " + nums[pivot]);
        // for (int i = left; i <= right; ++i) {
        //     System.out.print(nums[i] + ", ");
        // }
        // System.out.println();

        swap(nums, pivot, right);

        pivot = right;

        int p = left;

        for (int i = left; i < right; ++i) {
            if (nums[i] <= nums[pivot]) {
                swap(nums, i, p);
                ++p;
            }
        }

        swap(nums, p, pivot);

        // for (int i = left; i <= right; ++i) {
        //     System.out.print(nums[i] + ", ");
        // }
        // System.out.println();

        if (nums.length - k == p) {
            return nums[p];
        }
        else if (nums.length - k > p) {
            return quickSelect(nums, k, p + 1, right);
        }
        else {
            return quickSelect(nums, k, left, p - 1);
        }
    }

    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, k, 0, nums.length - 1);
    }
}