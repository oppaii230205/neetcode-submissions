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
        vector<bool> isNonOverlap(n, true);

        while (i < n) {
            int last = res.size() - 1;
            if (intervals[i][0] <= res[last][1]) {
                res.push_back({res[last][0], max(res[last][1], intervals[i][1])}); // why cannot use emplace_back here?
                isNonOverlap[last] = false; // mark the previous last as overlapped
            }
            else {
                res.emplace_back(intervals[i]);
            }

            ++i;
        }

        vector<vector<int>> finalRes;
        for (int i = 0; i < res.size(); ++i) {
            if (isNonOverlap[i]) {
                finalRes.emplace_back(res[i]);
            }
        }

        return finalRes;
    }
};