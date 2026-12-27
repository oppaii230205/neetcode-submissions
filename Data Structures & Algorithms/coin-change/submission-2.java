class Solution {
    public int dfs(int[] coins, int amount, long curSum, int count, Map<Long, Integer> cache) {
        if (curSum == amount) {
            return 0;
        }

        else if (curSum > amount) {
            return -1;
        }

        if (cache.containsKey(curSum)) {
            return cache.get(curSum);
        }

        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int val = dfs(coins, amount, curSum + coin, count, cache);
            if (val != -1) {
                min = Math.min(min, val + 1);
            }
        }

        cache.put(curSum, min != Integer.MAX_VALUE ? min : -1);
        return cache.get(curSum);
    }

    public int coinChange(int[] coins, int amount) {
        Map<Long, Integer> cache = new HashMap<>();
        int res = dfs(coins, amount, 0, 0, cache);

        return res;
    }
}