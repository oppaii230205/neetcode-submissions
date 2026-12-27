class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        backtrack(nums, 0, res);

        return res;
    }

    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    void backtrack(int[] nums, int i, List<List<Integer>> res) {
        if (i == nums.length) {
            List<Integer> list = Arrays.stream(nums).boxed().collect(Collectors.toList());
            res.add(list);
            return;
        }

        for (int j = i; j < nums.length; ++j) {
            swap(nums, i, j);
            backtrack(nums, i + 1, res);
            swap(nums, j, i);
        }
    }
}