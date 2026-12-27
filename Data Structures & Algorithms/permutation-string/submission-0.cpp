class Solution {
public:
    bool isSatisfied(const vector<int>& count) {
        for (const int& num : count) {
            if (num != 0)
                return false;
        }

        return true;
    }

    bool checkInclusion(string s1, string s2) {
        vector<int> count(26, 0);
        for (const char& c : s1) {
            count[c - 'a']++;
        }

        // Sliding window
        int l = -1;
        for (int r = 0; r < s2.size(); ++r) {
            count[s2[r] - 'a']--;

            while (count[s2[r] - 'a'] < 0) {
                l++;
                count[s2[l] - 'a']++;
            }

            if (isSatisfied(count))
                return true;
        }

        return false;
    }
};