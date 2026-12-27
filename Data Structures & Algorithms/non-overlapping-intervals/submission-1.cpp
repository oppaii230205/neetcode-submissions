class Solution {
public:
    int eraseOverlapIntervals(vector<vector<int>>& intervals) {
        sort(intervals.begin(), intervals.end());

        int res = 0;
        int last = intervals[0][1];

        for (int i = 1; i < intervals.size(); ++i) {
            if (intervals[i][0] < last) { // coincide -> delete
                res++;
                last = min(last, intervals[i][1]);
            }
            else {
                last = max(last, intervals[i][1]);
            }

        }

        return res;
    }
};