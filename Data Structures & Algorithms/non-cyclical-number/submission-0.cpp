class Solution {
public:
    unordered_set<int> isVisited;

    bool isHappy(int n) {
        if (isVisited.contains(n)) {
            return false;
        }
        if (n == 1) {
            return true;
        }

        isVisited.insert(n);

        int sum = 0;
        while (n != 0) {
            sum += (n % 10) * (n % 10);
            n /= 10;
        }
        return isHappy(sum);
    }
};