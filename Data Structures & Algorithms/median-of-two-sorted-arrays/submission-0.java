class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] a = nums1;
        int[] b = nums2;

        // 'a.length' is always smaller
        if (a.length > b.length) {
            a = nums2;
            b = nums1;
        }

        int total = a.length + b.length;
        int half = total / 2;

        int left = 0;
        int right = a.length - 1;

        while (true) {
            int midA = left + (right - left + 1) / 2; // right partition include mid
            int midB = half - midA;

            int aLeft = midA - 1 >= 0 ? a[midA - 1] : Integer.MIN_VALUE;
            int aRight = midA < a.length ? a[midA] : Integer.MAX_VALUE;
            int bLeft = midB - 1 >= 0 ? b[midB - 1] : Integer.MIN_VALUE;
            int bRight = midB < b.length ? b[midB] : Integer.MAX_VALUE;

            if (aLeft <= bRight && bLeft <= aRight) {
                // odd
                if (total % 2 == 1) {
                    return Math.min(aRight, bRight);
                }
                // even
                else {
                    return (double)(Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2;
                }
            }
            else if (aLeft > bRight) {
                right = midA - 1;
            }
            else {
                left = midA + 1;
            }
        }
    }
}