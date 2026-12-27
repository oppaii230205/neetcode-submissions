class Solution {
    public int dfs(int[] nums, int target, int i, int curSum, Map<Pair<Integer, Integer>, Integer> dp) {
        if (i == nums.length) {
            if (curSum == target) {
                return 1;
            }
            else {
                return 0;
            }
        }
        
        Pair<Integer, Integer> p = new Pair<>(i, curSum);
        if (dp.containsKey(p)) {
            return dp.get(p);
        }

        int res = dfs(nums, target, i + 1, curSum + nums[i], dp) + dfs(nums, target, i + 1, curSum - nums[i], dp);
        dp.put(p, res);
        return res;
    }

    public int findTargetSumWays(int[] nums, int target) {
        Map<Pair<Integer, Integer>, Integer> dp = new HashMap<>();
        return dfs(nums, target, 0, 0, dp);
    }
}