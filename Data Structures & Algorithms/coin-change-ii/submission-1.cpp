// Method 1: Backtrack with memoization, O(m x n)
class Solution {
public:
    struct PairHash {
        size_t operator()(const pair<int, int>& p) const {
            return ((uint64_t)p.first << 32) | p.second;
        }
    };

unordered_map<pair<int,int>, string, PairHash> myMap;

    int backtrack(int amount, const vector<int>& coins, unordered_map<pair<int, int>, int, PairHash>& dp, int index, int cur) {
        if (cur > amount) {
            return 0;
        }
        else if (cur == amount) {
            return 1;
        }
        
        pair<int, int> key(index, cur);

        if (dp.contains(key)) {
            return dp[key];
        }

        int res = 0;
        for (int i = index; i < coins.size(); ++i) { // avoid duplicates
            int temp = backtrack(amount, coins, dp, i, cur + coins[i]);
            res += temp;
        }

        dp[key] = res;
        return res;
    }

    int change(int amount, vector<int>& coins) {
        unordered_map<pair<int, int>, int, PairHash> dp;
        return backtrack(amount, coins, dp, 0, 0);
    }
};