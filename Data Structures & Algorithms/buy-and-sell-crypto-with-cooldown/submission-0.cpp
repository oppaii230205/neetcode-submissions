class Solution {
public:
    int backtrack(const vector<int>& prices, unordered_map<string, int>& caches, int i, bool ableToBuy) {
        if (i >= prices.size()) {
            return 0;
        }

        string key = to_string(i) + "-" + to_string(ableToBuy);

        if (caches.contains(key)) {
            return caches[key];
        }

        if (ableToBuy) {
            int buy = backtrack(prices, caches, i + 1, !ableToBuy) - prices[i];
            int cooldown = backtrack(prices, caches, i + 1, ableToBuy);

            caches[key] = max(buy, cooldown);
            return caches[key];
        }
        else {
            int sell = backtrack(prices, caches, i + 2, !ableToBuy) + prices[i]; // equals to `sell = backtrack(prices, i + 2, true) + prices[i]`
            int cooldown = backtrack(prices, caches, i + 1, ableToBuy);
            
            caches[key] = max(sell, cooldown);
            return caches[key];
        }
    }

    int maxProfit(vector<int>& prices) {
        // (index, buying) -> max_val
        unordered_map<string, int> caches;
        return backtrack(prices, caches, 0, true);
    }
};