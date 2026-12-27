class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> res = new ArrayList<>();

        int idx = 0;
        for (int[] itv : intervals) {
            if (itv[0] < newInterval[0]) {
                res.add(itv);
                idx++;
            }
            else {
                break;
            }
        }

        // merge with the last element
        if (res.size() > 0 && res.get(res.size() - 1)[1] >= newInterval[0]) {
            res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], newInterval[1]);
        }
        else {
            res.add(newInterval);
        }

        // merge with the rest of intervals
        for (int i = idx; i < intervals.length; ++i) {
            int[] itv = intervals[i];

            if (res.get(res.size() - 1)[1] >= itv[0]) {
                res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], itv[1]);
            }
            else {
                res.add(itv);
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}