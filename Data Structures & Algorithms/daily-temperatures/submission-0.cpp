class Solution {
public:
    vector<int> dailyTemperatures(vector<int>& temperatures) {
        int n = temperatures.size();
        vector<int> res(n, 0);


        stack<pair<int, int>> s; // (temperature, index)
        for (int i = 0; i < n; ++i) {
            while (!s.empty() && temperatures[i] > s.top().first) {
                int stackIndex = s.top().second;
                s.pop();

                res[stackIndex] = i - stackIndex;
            }
            s.push({temperatures[i], i});
        }

        return res;
    }
};