class Solution {
    public String longestPalindrome(String s) {
        int leftAns = -1;
        int rightAns = -2;

        for (int i = 0; i < s.length(); ++i) {
            // Odd-length palindrome
            int left = i - 1;
            int right = i + 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if ((right - left + 1) > (rightAns - leftAns + 1)) {
                    leftAns = left;
                    rightAns = right;
                }
                --left;
                ++right;
            }

            // Even-length palindrome
            left = i;
            right = i + 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if ((right - left + 1) > (rightAns - leftAns + 1)) {
                    leftAns = left;
                    rightAns = right;
                }
                --left;
                ++right;
            }
        }

        return leftAns != -1 ? s.substring(leftAns, rightAns + 1) : s.substring(0, 1);
    }
}