class Solution {
public:
    bool mergeTriplets(vector<vector<int>>& triplets, vector<int>& target) {
        int n = triplets.size();

        int aMax = 0;
        int bMax = 0;
        int cMax = 0;
        for (int i = 0; i < n; ++i) {
            if (triplets[i][0] > target[0] ||
            triplets[i][1] > target[1] ||
            triplets[i][2] > target[2]) {
                continue;
            }
            aMax = max(aMax, triplets[i][0]);
            bMax = max(bMax, triplets[i][1]);
            cMax = max(cMax, triplets[i][2]);
        }

        return aMax == target[0] && bMax == target[1] && cMax == target[2];
    }
};