// Time: O(n)
// Space: O(1) (optimize)
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int first = 0; // cost to reach first step (0th element) is 0
        int second = 0; // cost to reach second step (1th element) is 0

        for (int i = 2; i <= cost.length; ++i) {
            int res = Math.min(first + cost[i - 2], second + cost[i - 1]);
            first = second;
            second = res;
        }

        return second;
    }
}