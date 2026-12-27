class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {
        // 1. Sort the intervals based on their starts
        sort(intervals.begin(), intervals.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] < b[0];
        });

        // Test
        // for (int i = 0; i < intervals.size(); ++i) {
        //     cout << '[' << intervals[i][0] << ", " << intervals[i][1] << "]" << endl;
        // }

        // 2. Merging
        vector<vector<int>> res;
        int n = intervals.size();

        res.emplace_back(intervals[0]); // first interval
        int i = 1;

        while (i < n) {
            int last = res.size() - 1;
            if (intervals[i][0] <= res[last][1]) {
                res[last][1] = max(res[last][1], intervals[i][1]);
            }
            else {
                res.emplace_back(intervals[i]);
            }

            ++i;
        }

        return res;
    }
};