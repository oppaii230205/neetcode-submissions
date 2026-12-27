class Solution {
public:
    bool wordBreak(string s, vector<string>& wordDict) {
        int n = s.size();
        vector<bool> dp(n + 1, false);
        dp[n] = true;

        // Method 1: DP using wordDict
        // for (int i = n - 1; i >= 0; --i) {
        //     for (const string& word : wordDict) {
        //         if (i + word.size() <= s.size() && s.substr(i, word.size()) == word) {
        //             dp[i] = dp[i + word.size()];
        //         }

        //         if (dp[i]) {
        //             break;
        //         }
        //     }
        // }

        // Method 2: DP at each character
        unordered_set<string> words;
        for (const auto& word : wordDict) {
            words.insert(word);
        }

        for (int i = n - 1; i >= 0; --i) {
            for (int j = i; j < n; ++j) {
                string temp = s.substr(i, j - i + 1);
                if (words.contains(temp)) {
                    dp[i] = dp[i + temp.size()];
                }

                if (dp[i]) {
                    break;
                }
            }
        }

        return dp[0];
    }
};