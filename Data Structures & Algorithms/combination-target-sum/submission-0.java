class Solution {
    public void dfs(int[] candidates, int target, int i, List<Integer> curList, int curSum, Set<List<Integer>> res) {
        if (curSum == target) {
            res.add(new ArrayList<>(curList));
            return;
        }

        else if (curSum > target) {
            return;
        }

        if (i == candidates.length) {
            return;
        }

        curList.add(candidates[i]);
        dfs(candidates, target, i, curList, curSum + candidates[i], res);
        curList.remove(curList.size() - 1);

        curList.add(candidates[i]);
        dfs(candidates, target, i + 1, curList, curSum + candidates[i], res);
        curList.remove(curList.size() - 1);
        
        dfs(candidates, target, i + 1, curList, curSum, res);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> curList = new ArrayList<>();
        Set<List<Integer>> res = new HashSet<>();
        dfs(candidates, target, 0, curList, 0, res);

        return new ArrayList<>(res);
    }
}