class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        TreeMap<Integer, Integer> ms = new TreeMap<>(); // fake multi-set in C++, mapping (value -> count)
        int[] res = new int[nums.length - k + 1];

        for (int i = 0; i < k; ++i) {
            // ms.put(nums[i], 1 + (ms.get(nums[i]) != null ? ms.get(nums[i]) : 0));
            ms.put(nums[i], ms.getOrDefault(nums[i], 0) + 1);
        }

        res[0] = ms.lastKey();
        for (int i = 1; i < nums.length - k + 1; ++i) {
            // remove
            ms.put(nums[i - 1], ms.get(nums[i - 1]) - 1);
            if (ms.get(nums[i - 1]) == 0) {
                ms.remove(nums[i - 1]);
            }

            // add
            // ms.put(nums[i + k - 1], 1 + (ms.get(nums[i + k - 1]) != null ? ms.get(nums[i + k - 1]) : 0));
            ms.put(nums[i + k - 1], ms.getOrDefault(nums[i + k - 1], 0) + 1);

            res[i] = ms.lastKey();
        }

        return res;
    }
}