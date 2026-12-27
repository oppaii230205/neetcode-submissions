class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int res = 0;

        for (int num : set) {
            // is it the start of the sequence?
            if (!set.contains(num - 1)) {
                // go through the sequence
                int start = num;
                int len = 0;

                while (set.contains(start)) {
                    len++;
                    start++;
                }

                res = Math.max(res, len);
            }
        }

        return res;
    }
}