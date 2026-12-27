class Solution {
    private int res = Integer.MAX_VALUE;

    public int dfs(int[] coins, int amount, int i, int curSum, int count) {
        if (curSum == amount) {
            res = Math.min(res, count);
            return count;
        }

        else if (curSum > amount) {
            return -1;
        }

        if (i == coins.length) {
            return -1;
        }

        // int firstChoice = dfs(coins, amount, i, curSum + coins[i], count + 1);
        dfs(coins, amount, i, curSum + coins[i], count + 1);

        // if (firstChoice != -1) {
        //     return firstChoice;
        // }

        return dfs(coins, amount, i + 1, curSum, count);
    }

    public int coinChange(int[] coins, int amount) {
        Arrays.sort(coins);
        int n = coins.length;
        
        // reverse
        for (int i = 0; i < n / 2; ++i) {
            int temp = coins[i];
            coins[i] = coins[n - 1 - i];
            coins[n - 1 - i] = temp;
        }


        // Check
        // for (int coin : coins) {
        //     System.out.println(coin);
        // }

        // return dfs(coins, amount, 0, 0, 0);
        dfs(coins, amount, 0, 0, 0);
        return res != Integer.MAX_VALUE ? res : -1;
    }
}