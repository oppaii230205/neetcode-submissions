class Solution {
public:
    int calculateTotalHours(const vector<int>& piles, int k) {
        int total = 0;
        for (int i = 0; i < piles.size(); i++) {
            total += ceil(1.0 * piles[i] / k); 
        }

        return total;
    }

    int minEatingSpeed(vector<int>& piles, int h) {
        // Finding the maximum pile
        int maxPile = piles[0];
        for (int i = 1; i < piles.size(); i++)
            if (piles[i] > maxPile)
                maxPile = piles[i];

        // Binary Search to find k: 1 <= k <= m
        int left = 1;
        int right = maxPile;
        int res = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            int total = calculateTotalHours(piles, mid);
            if (h < total) {
                // right = mid - 1;
                left = mid + 1;
            }
            else if (h > total) {
                res = mid;
                right = mid - 1;
            }
            else {
                res = mid;
                right = mid - 1;
            }
        }

        return res;
    }
};
